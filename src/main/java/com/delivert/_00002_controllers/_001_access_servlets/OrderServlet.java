package com.delivert._00002_controllers._001_access_servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import com.delivert._00005_DBConnection.DBConnection;

@WebServlet("/order/*")
public class OrderServlet extends HttpServlet {

    // ================= CORS =================
    private void setCors(HttpServletResponse res) {
        res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization, Accept");
        res.setHeader("Access-Control-Allow-Credentials", "true");
    }

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse res) {
        setCors(res);
        res.setStatus(HttpServletResponse.SC_OK);
    }

    // ================= ROUTER =================
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        setCors(res);
        res.setContentType("application/json");

        String path = req.getPathInfo();

        try {
            if (path == null) return;

           switch (path) {

    case "/my-orders":
        getMyOrders(req, res);
        break;

    case "/history":   // 🔥 ضيف دي
        getOrderHistory(req, res);
        break;
}

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().write("ERROR");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        setCors(res);

        String path = req.getPathInfo();

        try {
            if (path == null) return;

            switch (path) {
    case "/create":
        createOrder(req, res);
        break;
}
        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().write("ERROR");
        }
    }

    // ================= CREATE ORDER =================
    private void createOrder(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        String userParam = req.getParameter("userId");
        if (userParam == null) {
            res.getWriter().write("NO_USER");
            return;
        }

        int userId = Integer.parseInt(userParam);

        double distance = Double.parseDouble(req.getParameter("distance"));
        double weight = Double.parseDouble(req.getParameter("weight"));

        String pickup = req.getParameter("pickupAddress");
        String delivery = req.getParameter("deliveryAddress");
        String description = req.getParameter("description");
        String category = req.getParameter("category");

        PreparedStatement psPrice = conn.prepareStatement(
            "SELECT price FROM Distance_Price ORDER BY effective_date DESC LIMIT 1"
        );

        ResultSet rsPrice = psPrice.executeQuery();

        double pricePerKm = 3;
        if (rsPrice.next()) pricePerKm = rsPrice.getDouble("price");

        double weightFee = weight * 2;
        double total = (distance * pricePerKm) + weightFee;

        PreparedStatement ps1 = conn.prepareStatement(
            "INSERT INTO Orders (customer_id, order_date, order_type, base_price, weight_fee, total_cost) VALUES (?, NOW(), ?, ?, ?, ?)",
            Statement.RETURN_GENERATED_KEYS
        );

        ps1.setInt(1, userId);
        ps1.setString(2, "delivery");
        ps1.setDouble(3, total);
        ps1.setDouble(4, weightFee);
        ps1.setDouble(5, total);

        ps1.executeUpdate();

        ResultSet rs = ps1.getGeneratedKeys();
        int orderId = 0;
        if (rs.next()) orderId = rs.getInt(1);

        PreparedStatement ps2 = conn.prepareStatement(
            "INSERT INTO Package (order_id, pickup_address, delivery_address, dimension, content_description, weight) VALUES (?, ?, ?, ?, ?, ?)",
            Statement.RETURN_GENERATED_KEYS
        );

        ps2.setInt(1, orderId);
        ps2.setString(2, pickup);
        ps2.setString(3, delivery);
        ps2.setString(4, "N/A");
        ps2.setString(5, "Category: " + category + " | " + description);
        ps2.setDouble(6, weight);

        ps2.executeUpdate();

        ResultSet rsPack = ps2.getGeneratedKeys();
        int packageId = 0;
        if (rsPack.next()) packageId = rsPack.getInt(1);

        PreparedStatement psStatus = conn.prepareStatement(
            "INSERT INTO Package_Status (package_id, status_id, update_date) VALUES (?, 1, NOW())"
        );

        psStatus.setInt(1, packageId);
        psStatus.executeUpdate();

        res.getWriter().write("{\"orderId\":" + orderId + "}");
    }

    // ================= GET MY ORDERS =================
    private void getMyOrders(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        String idParam = req.getParameter("id");

        if (idParam == null) {
            res.getWriter().write("[]");
            return;
        }

        int userId = Integer.parseInt(idParam);

        String q =
            "SELECT o.order_id, o.total_cost, p.pickup_address, p.delivery_address, " +
            "s.status_text, DATE_FORMAT(ps.update_date, '%Y-%m-%d %H:%i:%s') AS update_date " +
            "FROM Orders o " +
            "JOIN Package p ON o.order_id = p.order_id " +
            "JOIN Package_Status ps ON ps.package_id = p.package_id " +
            "JOIN Status s ON s.status_id = ps.status_id " +
            "WHERE o.customer_id=? " +
            "AND ps.update_date = (SELECT MAX(ps2.update_date) FROM Package_Status ps2 WHERE ps2.package_id = p.package_id)";

        PreparedStatement stmt = conn.prepareStatement(q);
        stmt.setInt(1, userId);

        ResultSet rs = stmt.executeQuery();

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
        res.getWriter().write(json.toString());
    }
    private void getOrderHistory(HttpServletRequest req, HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();

    String orderParam = req.getParameter("orderId");

    if (orderParam == null) {
        res.getWriter().write("[]");
        return;
    }

    int orderId = Integer.parseInt(orderParam);

    PreparedStatement ps = conn.prepareStatement(
        "SELECT s.status_text, DATE_FORMAT(ps.update_date, '%Y-%m-%d %H:%i:%s') AS update_date " +
        "FROM Package p " +
        "JOIN Package_Status ps ON p.package_id = ps.package_id " +
        "JOIN Status s ON ps.status_id = s.status_id " +
        "WHERE p.order_id=? " +
        "ORDER BY ps.update_date ASC"
    );

    ps.setInt(1, orderId);

    ResultSet rs = ps.executeQuery();

    StringBuilder json = new StringBuilder("[");
    boolean first = true;

    while (rs.next()) {

        if (!first) json.append(",");
        first = false;

        json.append("{")
            .append("\"status\":\"").append(rs.getString("status_text")).append("\",")
            .append("\"time\":\"").append(rs.getString("update_date")).append("\"")
            .append("}");
    }

    json.append("]");

    res.getWriter().write(json.toString());
}
}