package com.delivert._00002_controllers._001_access_servlets;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

import com.delivert._00005_DBConnection.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet(name = "AuthServlet", urlPatterns = {"/auth/*"})
public class AuthServlet extends HttpServlet {

    private void setCors(HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
    }

    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        setCors(response);
        response.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        setCors(response);
        response.setContentType("text/plain");

        String path = request.getPathInfo();

        if (path == null) {
            response.getWriter().write("INVALID_ENDPOINT");
            return;
        }

        switch (path) {
            case "/login":
                handleLogin(request, response);
                break;

            case "/register":
                handleRegister(request, response);
                break;

            default:
                response.getWriter().write("NOT_FOUND");
        }
    }

    // ================= LOGIN =================
    private void handleLogin(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("loginId");
        String password = request.getParameter("password");

        try {
            Connection conn = DBConnection.getConnection();

            if (conn == null) {
                response.getWriter().write("DB_ERROR");
                return;
            }

            // 🔹 CUSTOMER LOGIN
            String q1 = "SELECT customer_id FROM Customer WHERE cust_email=? AND cust_password=?";
            PreparedStatement s1 = conn.prepareStatement(q1);
            s1.setString(1, email);
            s1.setString(2, password);

            ResultSet r1 = s1.executeQuery();

           if (r1.next()) {

    int userId = r1.getInt("customer_id");

    // 🔥 أهم سطر
    HttpSession session = request.getSession();
    session.setAttribute("userId", userId);

    response.getWriter().write("CUSTOMER:" + userId);
    return;
}

            // 🔹 STAFF LOGIN (🔥 FIXED)
            String q2 = "SELECT s.staff_id, r.role_name FROM Staff s " +
                    "JOIN Staff_Role sr ON s.staff_id = sr.staff_id " +
                    "JOIN Roles r ON sr.role_id = r.role_id " +
                    "WHERE s.staff_email=? AND s.staff_password=?";

            PreparedStatement s2 = conn.prepareStatement(q2);
            s2.setString(1, email);
            s2.setString(2, password);

            ResultSet r2 = s2.executeQuery();

            ArrayList<String> roles = new ArrayList<>();
            int staffId = 0;

            while (r2.next()) {
                roles.add(r2.getString("role_name").toUpperCase());
                staffId = r2.getInt("staff_id");
            }

            if (!roles.isEmpty()) {
                // 🔥 أهم تعديل
                response.getWriter().write(String.join(",", roles) + ":0:" + staffId);
                return;
            }

            response.getWriter().write("FAIL");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("ERROR: " + e.getMessage());
        }
    }

    // ================= REGISTER =================
    private void handleRegister(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (password == null || password.length() < 8) {
            response.getWriter().write("Password must be at least 8 characters ❌");
            return;
        }

        String role = request.getParameter("role");
        String city = request.getParameter("city");
        String address = request.getParameter("address");

        try {
            Connection conn = DBConnection.getConnection();

            if (conn == null) {
                response.getWriter().write("DB_ERROR");
                return;
            }

            // CUSTOMER
            if ("customer".equalsIgnoreCase(role)) {

                String query = "INSERT INTO Customer VALUES (NULL, ?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(query);

                stmt.setString(1, firstName);
                stmt.setString(2, lastName);
                stmt.setString(3, email);
                stmt.setString(4, password);
                stmt.setString(5, city);
                stmt.setString(6, address);

                stmt.executeUpdate();

                response.getWriter().write("CUSTOMER_REGISTERED");
                return;
            }

            // STAFF
            String insertStaff = "INSERT INTO Staff (staff_f_name, staff_l_name, staff_email, staff_password) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(insertStaff, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, email);
            stmt.setString(4, password);

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            int staffId = 0;

            if (rs.next()) staffId = rs.getInt(1);

            String roleQuery = "SELECT role_id FROM Roles WHERE role_name=?";
            PreparedStatement roleStmt = conn.prepareStatement(roleQuery);
            roleStmt.setString(1, role.toLowerCase());

            ResultSet roleRs = roleStmt.executeQuery();

            if (!roleRs.next()) {
                response.getWriter().write("ROLE_NOT_FOUND");
                return;
            }

            int roleId = roleRs.getInt("role_id");

            String assign = "INSERT INTO Staff_Role VALUES (?, ?, NOW(), 3000, NULL)";
            PreparedStatement assignStmt = conn.prepareStatement(assign);

            assignStmt.setInt(1, staffId);
            assignStmt.setInt(2, roleId);

            assignStmt.executeUpdate();

            response.getWriter().write(role.toUpperCase() + "_REGISTERED");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("ERROR: " + e.getMessage());
        }
    }
}