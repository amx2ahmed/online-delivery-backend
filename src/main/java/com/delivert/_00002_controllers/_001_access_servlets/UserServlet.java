package com.delivert._00002_controllers._001_access_servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import com.delivert._00005_DBConnection.DBConnection;



@WebServlet("/user/*")
public class UserServlet extends HttpServlet {

    
    private void setCors(HttpServletResponse res) {
    res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
    res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
    res.setHeader("Access-Control-Allow-Headers", "Content-Type");
    res.setHeader("Access-Control-Allow-Credentials", "true");
}
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            setCors(res); // 🔥 ضيف دي
res.setContentType("application/json");
           
            

            String path = req.getPathInfo();

            if (path == null) {
                res.getWriter().write("[]");
                return;
            }

            switch (path) {
                case "/profile":
                    getProfile(req, res);
                    break;

                case "/orders":
                    getStaffOrders(req, res);
                    break;

                default:
                    res.getWriter().write("[]");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().write("[]");
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            setCors(res); // 🔥 ضيف دي

            String path = req.getPathInfo();

            if (path == null) {
                res.getWriter().write("INVALID");
                return;
            }

            switch (path) {
                case "/update-profile":
                    updateProfile(req, res);
                    break;

                default:
                    res.getWriter().write("INVALID");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().write("ERROR");
        }
    }

    // ================= GET PROFILE =================
    private void getProfile(HttpServletRequest req, HttpServletResponse res) throws Exception {

        res.setContentType("application/json");
        Connection conn = DBConnection.getConnection();

        int id = Integer.parseInt(req.getParameter("id"));

        String name = "", city = "", address = "", phone = "";

        // 🔥 CHECK IF STAFF
        PreparedStatement checkStaff = conn.prepareStatement(
            "SELECT staff_f_name, staff_l_name FROM Staff WHERE staff_id=?"
        );
        checkStaff.setInt(1, id);
        ResultSet staffRs = checkStaff.executeQuery();

        boolean isStaff = false;

        if (staffRs.next()) {
            isStaff = true;
            name = staffRs.getString("staff_f_name") + " " + staffRs.getString("staff_l_name");
        }

        // ================= CUSTOMER =================
        if (!isStaff) {

            PreparedStatement ps = conn.prepareStatement(
                "SELECT cust_f_name, cust_l_name, cust_address_city, cust_address_info " +
                "FROM Customer WHERE customer_id=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                name = rs.getString("cust_f_name") + " " + rs.getString("cust_l_name");
                city = rs.getString("cust_address_city");
                address = rs.getString("cust_address_info");
            }
        }

        // ================= PHONE =================
        if (!isStaff) {

            PreparedStatement phoneStmt = conn.prepareStatement(
                "SELECT phone_number FROM Customer_Phones WHERE customer_id=? LIMIT 1"
            );
            phoneStmt.setInt(1, id);
            ResultSet phoneRs = phoneStmt.executeQuery();

            if (phoneRs.next()) {
                phone = phoneRs.getString("phone_number");
            }

        } else {

            PreparedStatement phoneStmt = conn.prepareStatement(
                "SELECT phone_number FROM Staff_Phones WHERE staff_id=? LIMIT 1"
            );
            phoneStmt.setInt(1, id);
            ResultSet phoneRs = phoneStmt.executeQuery();

            if (phoneRs.next()) {
                phone = phoneRs.getString("phone_number");
            }
        }

        // ================= VEHICLE =================
        String vehicleType = "";
        String plate = "";
        String capacity = "";
        String status = "";

        if (isStaff) {

            PreparedStatement vehicleStmt = conn.prepareStatement(
                "SELECT v.type, v.plate_number, v.capacity, v.status " +
                "FROM Staff_Vehicle sv " +
                "JOIN Vehicle v ON sv.plate_number = v.plate_number " +
                "WHERE sv.staff_id=? " +
                "ORDER BY sv.assigned_date DESC LIMIT 1"
            );

            vehicleStmt.setInt(1, id);
            ResultSet vRs = vehicleStmt.executeQuery();

            if (vRs.next()) {
                vehicleType = vRs.getString("type");
                plate = vRs.getString("plate_number");
                capacity = String.valueOf(vRs.getInt("capacity"));
                status = vRs.getString("status");
            } else {
                System.out.println("❌ NO VEHICLE FOUND FOR STAFF ID = " + id);
            }
        }

        // ================= JSON =================
        String json = "{"
            + "\"name\":\"" + name.replace("\"", "") + "\","
            + "\"city\":\"" + (city == null ? "" : city) + "\","
            + "\"address\":\"" + (address == null ? "" : address) + "\","
            + "\"phone\":\"" + phone + "\","
            + "\"vehicleType\":\"" + vehicleType + "\","
            + "\"plateNumber\":\"" + plate + "\","
            + "\"capacity\":\"" + capacity + "\","
            + "\"vehicleStatus\":\"" + status + "\""
            + "}";

        res.getWriter().write(json);
    }

    // ================= GET DELIVERY ORDERS =================
    private void getStaffOrders(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();
        int id = Integer.parseInt(req.getParameter("id"));

        String q =
            "SELECT d.delivery_id, d.status, p.price " +
            "FROM Delivery d " +
            "JOIN Package p ON d.package_id = p.package_id " +
            "WHERE d.staff_id=?";

        PreparedStatement ps = conn.prepareStatement(q);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        StringBuilder json = new StringBuilder("[");

        while (rs.next()) {
            json.append("{")
                .append("\"id\":").append(rs.getInt("delivery_id")).append(",")
                .append("\"status\":\"").append(rs.getString("status")).append("\",")
                .append("\"price\":").append(rs.getDouble("price"))
                .append("},");
        }

        json.append("]");
        res.getWriter().write(json.toString().replace(",]", "]"));
    }

    // ================= UPDATE PROFILE =================
    private void updateProfile(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        int id = Integer.parseInt(req.getParameter("id"));
        String phone = req.getParameter("phone");

        String oldPass = req.getParameter("oldPassword");
        String newPass = req.getParameter("newPassword");

        PreparedStatement checkStaff = conn.prepareStatement(
            "SELECT staff_id FROM Staff WHERE staff_id=?"
        );
        checkStaff.setInt(1, id);
        ResultSet staffRs = checkStaff.executeQuery();

        boolean isStaff = staffRs.next();

        // PHONE
        if (phone != null && !phone.isEmpty()) {

            if (!isStaff) {

                PreparedStatement delete = conn.prepareStatement(
                    "DELETE FROM Customer_Phones WHERE customer_id=?"
                );
                delete.setInt(1, id);
                delete.executeUpdate();

                PreparedStatement insert = conn.prepareStatement(
                    "INSERT INTO Customer_Phones(customer_id, phone_number) VALUES (?, ?)"
                );
                insert.setInt(1, id);
                insert.setString(2, phone);
                insert.executeUpdate();

            } else {

                PreparedStatement delete = conn.prepareStatement(
                    "DELETE FROM Staff_Phones WHERE staff_id=?"
                );
                delete.setInt(1, id);
                delete.executeUpdate();

                PreparedStatement insert = conn.prepareStatement(
                    "INSERT INTO Staff_Phones(staff_id, phone_number) VALUES (?, ?)"
                );
                insert.setInt(1, id);
                insert.setString(2, phone);
                insert.executeUpdate();
            }
        }

        // PASSWORD
        if (newPass != null && !newPass.isEmpty()) {

            if (newPass.length() < 8) {
                res.getWriter().write("Password must be at least 8 characters ❌");
                return;
            }

            if (!isStaff) {

                PreparedStatement check = conn.prepareStatement(
                    "SELECT cust_password FROM Customer WHERE customer_id=?"
                );
                check.setInt(1, id);
                ResultSet rs = check.executeQuery();

                if (rs.next()) {
                    if (!rs.getString("cust_password").equals(oldPass)) {
                        res.getWriter().write("Wrong old password ❌");
                        return;
                    }
                }

                PreparedStatement update = conn.prepareStatement(
                    "UPDATE Customer SET cust_password=? WHERE customer_id=?"
                );
                update.setString(1, newPass);
                update.setInt(2, id);
                update.executeUpdate();

            } else {

                PreparedStatement check = conn.prepareStatement(
                    "SELECT staff_password FROM Staff WHERE staff_id=?"
                );
                check.setInt(1, id);
                ResultSet rs = check.executeQuery();

                if (rs.next()) {
                    if (!rs.getString("staff_password").equals(oldPass)) {
                        res.getWriter().write("Wrong old password ❌");
                        return;
                    }
                }

                PreparedStatement update = conn.prepareStatement(
                    "UPDATE Staff SET staff_password=? WHERE staff_id=?"
                );
                update.setString(1, newPass);
                update.setInt(2, id);
                update.executeUpdate();
            }
        }

        res.getWriter().write("UPDATED SUCCESSFULLY ✅");
    }
}