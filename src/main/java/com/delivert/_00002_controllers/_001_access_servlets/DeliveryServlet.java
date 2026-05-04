package com.delivert._00002_controllers._001_access_servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import com.delivert._00005_DBConnection.DBConnection;

@WebServlet("/delivery/*")
public class DeliveryServlet extends HttpServlet {

    private void setCors(HttpServletResponse res) {
        res.setHeader("Access-Control-Allow-Origin", "*");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type");
    }

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse res) {
        setCors(res);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        setCors(res);
        res.setContentType("application/json");

        String path = req.getPathInfo();

        try {
            if (path == null) return;

            switch (path) {
                case "/available":
                    getAvailableOrders(res);
                    break;

                case "/my-deliveries":
                    getMyDeliveries(req, res);
                    break;
                    case "/has-vehicle":
                   hasVehicle(req, res);
                   break;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        setCors(res);

        String path = req.getPathInfo();

        try {
            if (path == null) return;

            switch (path) {
                case "/accept":
                    acceptOrder(req, res);
                    break;

                case "/update-status":
                    updateStatus(req, res);
                    break;

                case "/add-vehicle":
                    addVehicle(req, res);
                    break;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= AVAILABLE =================
    private void getAvailableOrders(HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        String q =
            "SELECT o.order_id, o.total_cost, p.pickup_address, p.delivery_address " +
            "FROM Orders o " +
            "JOIN Package p ON o.order_id = p.order_id " +
            "LEFT JOIN Delivery d ON p.package_id = d.package_id " +
            "WHERE d.package_id IS NULL";

        PreparedStatement ps = conn.prepareStatement(q);
        ResultSet rs = ps.executeQuery();

        StringBuilder json = new StringBuilder("[");

        while (rs.next()) {
            json.append("{")
             .append("\"id\":").append(rs.getInt("order_id")).append(",")
             .append("\"price\":").append(rs.getDouble("total_cost")).append(",") // 👈 جديد
             .append("\"from\":\"").append(rs.getString("pickup_address")).append("\",")
             .append("\"to\":\"").append(rs.getString("delivery_address")).append("\"")
             .append("},");
        }

        json.append("]");
        res.getWriter().write(json.toString().replace(",]", "]"));
    }

    // ================= MY DELIVERIES =================
private void getMyDeliveries(HttpServletRequest req, HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();
    int staffId = Integer.parseInt(req.getParameter("staffId"));

    String q =
    "SELECT o.order_id, o.total_cost, " +
    "p.pickup_address, p.delivery_address, " +
    "s.status_text, " +
    "DATE_FORMAT(ps.update_date, '%Y-%m-%d %H:%i:%s') AS update_date " +
    "FROM Delivery d " +
    "JOIN Package p ON d.package_id = p.package_id " +
    "JOIN Orders o ON p.order_id = o.order_id " +

    "JOIN Package_Status ps " +
    "  ON ps.package_id = p.package_id " +
    "  AND ps.update_date = ( " +
    "    SELECT MAX(ps2.update_date) " +
    "    FROM Package_Status ps2 " +
    "    WHERE ps2.package_id = p.package_id " +
    "  ) " +

    "JOIN Status s ON s.status_id = ps.status_id " +

    "WHERE d.staff_id=?";

    PreparedStatement ps = conn.prepareStatement(q);
    ps.setInt(1, staffId);

    ResultSet rs = ps.executeQuery();

    StringBuilder json = new StringBuilder("[");
    boolean first = true;

    while (rs.next()) {

        if (!first) json.append(",");
        first = false;

        json.append("{")
            .append("\"id\":").append(rs.getInt("order_id")).append(",")
            .append("\"status\":\"").append(rs.getString("status_text")).append("\",")
            .append("\"time\":\"").append(rs.getString("update_date")).append("\",")
            .append("\"price\":").append(rs.getDouble("total_cost")).append(",")
            .append("\"from\":\"").append(rs.getString("pickup_address")).append("\",")
            .append("\"to\":\"").append(rs.getString("delivery_address")).append("\"")
            .append("}");
    }

    json.append("]");

    rs.close();
    ps.close();
    conn.close();

    res.getWriter().write(json.toString());
}

    // ================= ACCEPT =================
    private void acceptOrder(HttpServletRequest req, HttpServletResponse res) throws Exception {

        try {
            Connection conn = DBConnection.getConnection();

            int orderId = Integer.parseInt(req.getParameter("orderId"));
            int staffId = Integer.parseInt(req.getParameter("staffId"));

            PreparedStatement psPack = conn.prepareStatement(
                "SELECT package_id FROM Package WHERE order_id=?"
            );
            psPack.setInt(1, orderId);
            ResultSet rs = psPack.executeQuery();

            if (!rs.next()) {
                res.getWriter().write("{\"error\":\"NO PACKAGE FOUND\"}");
                return;
            }

            int packageId = rs.getInt("package_id");

            // ✅ FIXED هنا
            PreparedStatement psVehicle = conn.prepareStatement(
                "SELECT v.plate_number " +
                "FROM Staff_Vehicle sv " +
                "JOIN Vehicle v ON sv.plate_number = v.plate_number " +
                "WHERE sv.staff_id=? AND v.status='APPROVED' " +
                "ORDER BY sv.assigned_date DESC LIMIT 1"
            );

            psVehicle.setInt(1, staffId);
            ResultSet rv = psVehicle.executeQuery();

            if (!rv.next()) {
                res.getWriter().write("{\"error\":\"NO APPROVED VEHICLE\"}");
                return;
            }

            String plate = rv.getString("plate_number");

            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Delivery (package_id, staff_id, plate_number, distance_id) VALUES (?, ?, ?, 1)"
            );

            ps.setInt(1, packageId);
            ps.setInt(2, staffId);
            ps.setString(3, plate);
            ps.executeUpdate();

            PreparedStatement psStatus = conn.prepareStatement(
                "INSERT INTO Package_Status (package_id, status_id, update_date) VALUES (?, 2, NOW(6))"
            );

            psStatus.setInt(1, packageId);
            psStatus.executeUpdate();

            res.getWriter().write("{\"message\":\"ACCEPTED\"}");

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    // ================= UPDATE STATUS =================
    private void updateStatus(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        int orderId = Integer.parseInt(req.getParameter("orderId"));
        String status = req.getParameter("status");

        PreparedStatement psStatusId = conn.prepareStatement(
            "SELECT status_id FROM Status WHERE status_text=?"
        );

        psStatusId.setString(1, status.toUpperCase().replace(" ", "_"));
        ResultSet rs = psStatusId.executeQuery();

        int statusId = 1;
        if (rs.next()) statusId = rs.getInt("status_id");

        PreparedStatement psPack = conn.prepareStatement(
            "SELECT package_id FROM Package WHERE order_id=?"
        );

        psPack.setInt(1, orderId);
        ResultSet rsPack = psPack.executeQuery();

        int packageId = 0;
        if (rsPack.next()) packageId = rsPack.getInt("package_id");

        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO Package_Status (package_id, status_id, update_date) VALUES (?, ?, NOW(6))"
        );

        ps.setInt(1, packageId);
        ps.setInt(2, statusId);
        ps.executeUpdate();

        res.getWriter().write("{\"message\":\"UPDATED\"}");
    }

    // ================= ADD VEHICLE =================
    private void addVehicle(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        String plate = req.getParameter("plate");
        String type = req.getParameter("type");
        int capacity = Integer.parseInt(req.getParameter("capacity"));
        int staffId = Integer.parseInt(req.getParameter("staffId"));

        // ✅ منع تكرار العربية
        PreparedStatement check = conn.prepareStatement(
            "SELECT 1 FROM Vehicle WHERE plate_number=?"
        );
        check.setString(1, plate);
        ResultSet rs = check.executeQuery();

        if (rs.next()) {
            res.getWriter().write("Vehicle already exists ❌");
            return;
        }

        // insert vehicle
        PreparedStatement v = conn.prepareStatement(
            "INSERT INTO Vehicle (plate_number, type, capacity, status) VALUES (?, ?, ?, 'PENDING')"
        );

        v.setString(1, plate);
        v.setString(2, type);
        v.setInt(3, capacity);
        v.executeUpdate();

        // ✅ منع تكرار الربط
        PreparedStatement checkLink = conn.prepareStatement(
            "SELECT 1 FROM Staff_Vehicle WHERE staff_id=? AND plate_number=?"
        );

        checkLink.setInt(1, staffId);
        checkLink.setString(2, plate);
        ResultSet rl = checkLink.executeQuery();

        if (!rl.next()) {
            PreparedStatement sv = conn.prepareStatement(
                "INSERT INTO Staff_Vehicle (staff_id, plate_number, assigned_date) VALUES (?, ?, NOW())"
            );

            sv.setInt(1, staffId);
            sv.setString(2, plate);
            sv.executeUpdate();
        }

        res.getWriter().write("Vehicle added and waiting approval ⏳");
    }
    private void hasVehicle(HttpServletRequest req, HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();
    int staffId = Integer.parseInt(req.getParameter("staffId"));

    PreparedStatement ps = conn.prepareStatement(
        "SELECT COUNT(*) FROM Staff_Vehicle sv " +
        "JOIN Vehicle v ON sv.plate_number = v.plate_number " +
        "WHERE sv.staff_id=? AND v.status='APPROVED'"
    );

    ps.setInt(1, staffId);
    ResultSet rs = ps.executeQuery();

    boolean hasVehicle = false;

    if (rs.next()) {
        hasVehicle = rs.getInt(1) > 0;
    }

    res.setContentType("application/json");
    res.getWriter().write("{\"hasVehicle\":" + hasVehicle + "}");
}
}