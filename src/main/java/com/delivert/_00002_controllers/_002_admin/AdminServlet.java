package com.delivert._00002_controllers._002_admin;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.delivert._00005_DBConnection.DBConnection;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setHeader("Access-Control-Allow-Origin", "*");
        res.setContentType("application/json");

        String path = req.getPathInfo();

        try {
            switch (path) {

                case "/all-staff": getAllStaff(res); break;
                case "/all-customers": getAllCustomers(res); break;
                case "/all-orders": getAllOrders(res); break;

                case "/delete-staff": deleteStaff(req, res); break;
                case "/delete-customer": deleteCustomer(req, res); break;

                case "/staff-orders": getStaffOrders(req, res); break;
                
                case "/pending-vehicles": getPendingVehicles(res); break;

                default: res.getWriter().write("[]");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().write("[]");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setHeader("Access-Control-Allow-Origin", "*");

        String path = req.getPathInfo();

        try {
            switch (path) {

                case "/add-staff": addStaff(req, res); break;
                case "/update-staff": updateStaff(req, res); break;

                case "/add-customer": addCustomer(req, res); break;

                case "/update-order": updateOrder(req, res); break;

                
                case "/approve-vehicle": approveVehicle(req, res); break;
                case "/reject-vehicle": rejectVehicle(req, res); break;
                
                
                default: res.getWriter().write("INVALID");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().write(e.getMessage());
        }
    }

    // ================= STAFF =================

private void getAllStaff(HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();

    String q =
        "SELECT s.staff_id, s.staff_f_name, s.staff_l_name, " +
        "IFNULL(r.role_name, 'No Role') AS role_name, " +
        "IFNULL(sr.current_salary, 0) AS current_salary, " +
        "sr.manager_staff_id, " +
        "IFNULL(m.staff_f_name, 'None') AS manager_name, " +

        // 🔥 أهم تعديل هنا
        "(SELECT COUNT(*) FROM Delivery d WHERE d.staff_id = s.staff_id) AS orders_count " +

        "FROM Staff s " +
        "LEFT JOIN Staff_Role sr ON s.staff_id = sr.staff_id " +
        "LEFT JOIN Roles r ON sr.role_id = r.role_id " +
        "LEFT JOIN Staff m ON sr.manager_staff_id = m.staff_id";

    ResultSet rs = conn.prepareStatement(q).executeQuery();

    StringBuilder json = new StringBuilder("[");

    while (rs.next()) {

        json.append("{")
            .append("\"id\":").append(rs.getInt("staff_id")).append(",")
            .append("\"name\":\"")
            .append(rs.getString("staff_f_name")).append(" ")
            .append(rs.getString("staff_l_name")).append("\",")

            .append("\"role\":\"").append(rs.getString("role_name")).append("\",")

            .append("\"salary\":")
            .append(rs.getObject("current_salary") == null ? 0 : rs.getDouble("current_salary"))
            .append(",")

            .append("\"manager\":\"")
            .append(rs.getString("manager_name"))
            .append("\",")

            .append("\"managerId\":")
            .append(rs.getObject("manager_staff_id") == null ? 0 : rs.getInt("manager_staff_id"))
            .append(",")

            .append("\"ordersCount\":").append(rs.getInt("orders_count"))

            .append("},");
    }

    json.append("]");
    res.getWriter().write(json.toString().replace(",]", "]"));
}

    private void addStaff(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        String q = "INSERT INTO Staff (staff_f_name, staff_l_name, staff_email, staff_password) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);

        stmt.setString(1, req.getParameter("firstName"));
        stmt.setString(2, req.getParameter("lastName"));
        stmt.setString(3, req.getParameter("email"));
        stmt.setString(4, req.getParameter("password"));

        stmt.executeUpdate();

        ResultSet rs = stmt.getGeneratedKeys();
        rs.next();
        int staffId = rs.getInt(1);

        PreparedStatement r = conn.prepareStatement("SELECT role_id FROM Roles WHERE role_name=?");
        r.setString(1, req.getParameter("role"));

        ResultSet rr = r.executeQuery();
        rr.next();
        int roleId = rr.getInt(1);

        PreparedStatement s = conn.prepareStatement(
            "INSERT INTO Staff_Role VALUES (?, ?, NOW(6), ?, ?)"
        );

        s.setInt(1, staffId);
        s.setInt(2, roleId);
        s.setDouble(3, Double.parseDouble(req.getParameter("salary")));

        String managerId = req.getParameter("managerId");
        if (managerId == null || managerId.isEmpty()) {
            s.setNull(4, Types.INTEGER);
        } else {
            s.setInt(4, Integer.parseInt(managerId));
        }

        s.executeUpdate();

        res.getWriter().write("SUCCESS");
    }

   private void updateStaff(HttpServletRequest req, HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();

    if (conn == null) {
        res.getWriter().write("DB_ERROR");
        return;
    }

    int id = Integer.parseInt(req.getParameter("id"));
    String name = req.getParameter("name");
    String role = req.getParameter("role");
    String salaryParam = req.getParameter("salary");
    String managerId = req.getParameter("managerId");

    System.out.println("UPDATE DATA:");
    System.out.println("ID=" + id);
    System.out.println("NAME=" + name);
    System.out.println("ROLE=" + role);
    System.out.println("SALARY=" + salaryParam);
    System.out.println("MANAGER=" + managerId);

    // ================= NAME =================
    String[] parts = name.trim().split(" ");
    String first = parts[0];
    String last = parts.length > 1 ? parts[1] : "";

    PreparedStatement s1 = conn.prepareStatement(
        "UPDATE Staff SET staff_f_name=?, staff_l_name=? WHERE staff_id=?"
    );
    s1.setString(1, first);
    s1.setString(2, last);
    s1.setInt(3, id);
    int staffRows = s1.executeUpdate();

    System.out.println("Staff updated rows: " + staffRows);

    // ================= ROLE =================
    PreparedStatement r = conn.prepareStatement(
        "SELECT role_id FROM Roles WHERE LOWER(role_name)=LOWER(?)"
    );
    r.setString(1, role);

    ResultSet rs = r.executeQuery();

    if (!rs.next()) {
        res.getWriter().write("ROLE_NOT_FOUND");
        return;
    }

    int roleId = rs.getInt("role_id");

    double salary = 0;
    try {
        salary = Double.parseDouble(salaryParam);
    } catch (Exception e) {
        salary = 0;
    }

    Integer manager = null;
    try {
        if (managerId != null && !managerId.trim().isEmpty()) {
            manager = Integer.parseInt(managerId);
        }
    } catch (Exception e) {
        manager = null;
    }

    // ================= CHECK =================
    PreparedStatement check = conn.prepareStatement(
        "SELECT 1 FROM Staff_Role WHERE staff_id=?"
    );
    check.setInt(1, id);
    ResultSet checkRs = check.executeQuery();

    if (checkRs.next()) {

        PreparedStatement s2 = conn.prepareStatement(
            "UPDATE Staff_Role SET role_id=?, current_salary=?, manager_staff_id=? WHERE staff_id=?"
        );

        s2.setInt(1, roleId);
        s2.setDouble(2, salary);

        if (manager == null) {
            s2.setNull(3, Types.INTEGER);
        } else {
            s2.setInt(3, manager);
        }

        s2.setInt(4, id);

        int rows = s2.executeUpdate();

        System.out.println("Staff_Role updated rows: " + rows);

        if (rows == 0) {
            res.getWriter().write("UPDATE_FAILED");
            return;
        }

    } else {

        PreparedStatement insert = conn.prepareStatement(
            "INSERT INTO Staff_Role (staff_id, role_id, assigned_date, current_salary, manager_staff_id) VALUES (?, ?, NOW(6), ?, ?)"
        );

        insert.setInt(1, id);
        insert.setInt(2, roleId);
        insert.setDouble(3, salary);

        if (manager == null) {
            insert.setNull(4, Types.INTEGER);
        } else {
            insert.setInt(4, manager);
        }

        insert.executeUpdate();
    }

    res.getWriter().write("UPDATED");
}
    private void deleteStaff(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        PreparedStatement stmt = conn.prepareStatement(
            "DELETE FROM Staff WHERE staff_id=?"
        );

        stmt.setInt(1, Integer.parseInt(req.getParameter("id")));
        stmt.executeUpdate();

        res.getWriter().write("DELETED");
    }

    private void getStaffOrders(HttpServletRequest req, HttpServletResponse res) throws Exception {

        int staffId = Integer.parseInt(req.getParameter("id"));

        Connection conn = DBConnection.getConnection();

String q =
"SELECT o.order_id, " +
"s.status_text, " +
"DATE_FORMAT(ps.update_date, '%Y-%m-%d %H:%i:%s') AS update_date, " +
"c.cust_f_name, " +

"(SELECT phone_number FROM Customer_Phones cp WHERE cp.customer_id = c.customer_id LIMIT 1) AS phone_number " +

"FROM Delivery d " +
"JOIN Package p ON d.package_id = p.package_id " +
"JOIN Orders o ON p.order_id = o.order_id " +

"JOIN Package_Status ps ON ps.package_id = p.package_id " +
"JOIN Status s ON s.status_id = ps.status_id " +

"JOIN Customer c ON o.customer_id = c.customer_id " +

"WHERE d.staff_id=? " +

"ORDER BY o.order_id, ps.update_date ASC";

        PreparedStatement stmt = conn.prepareStatement(q);
        stmt.setInt(1, staffId);

        ResultSet rs = stmt.executeQuery();

        StringBuilder json = new StringBuilder("[");

 while (rs.next()) {
    json.append("{")
        .append("\"orderId\":").append(rs.getInt("order_id")).append(",")
        .append("\"status\":\"").append(rs.getString("status_text")).append("\",")
        .append("\"time\":\"").append(rs.getString("update_date")).append("\",")
        .append("\"customer\":\"").append(rs.getString("cust_f_name")).append("\",")
        .append("\"phone\":\"")
        .append(rs.getString("phone_number") == null ? "N/A" : rs.getString("phone_number"))
        .append("\"")
        .append("},");
}
// 🔥 الحل هنا
json.append("]");
res.getWriter().write(json.toString().replace(",]", "]"));

            }
    

    // ================= CUSTOMER =================

    private void getAllCustomers(HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        ResultSet rs = conn.prepareStatement(
            "SELECT customer_id, cust_f_name, cust_l_name, cust_email FROM Customer"
        ).executeQuery();

        StringBuilder json = new StringBuilder("[");

        while (rs.next()) {
            json.append("{")
                .append("\"id\":").append(rs.getInt(1)).append(",")
                .append("\"name\":\"").append(rs.getString(2)).append(" ").append(rs.getString(3)).append("\",")
                .append("\"email\":\"").append(rs.getString(4)).append("\"")
                .append("},");
        }

        json.append("]");
        res.getWriter().write(json.toString().replace(",]", "]"));
    }

    private void addCustomer(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        String q = "INSERT INTO Customer (cust_f_name, cust_l_name, cust_email, cust_password, cust_address_city, cust_address_info) VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement stmt = conn.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);

        stmt.setString(1, req.getParameter("firstName"));
        stmt.setString(2, req.getParameter("lastName"));
        stmt.setString(3, req.getParameter("email"));
        stmt.setString(4, req.getParameter("password"));
        stmt.setString(5, "Cairo");
        stmt.setString(6, "Default");

        stmt.executeUpdate();
String phone = req.getParameter("phone");

if (phone != null && !phone.isEmpty()) {

    PreparedStatement phoneStmt = conn.prepareStatement(
        "INSERT INTO Customer_Phones (customer_id, phone_number) VALUES (?, ?)"
    );

    ResultSet rs = stmt.getGeneratedKeys();
    if (rs.next()) {
        int customerId = rs.getInt(1);

        phoneStmt.setInt(1, customerId);
        phoneStmt.setString(2, phone);
        phoneStmt.executeUpdate();
    }
}
        res.getWriter().write("SUCCESS");
    }

    private void deleteCustomer(HttpServletRequest req, HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

        PreparedStatement stmt = conn.prepareStatement(
            "DELETE FROM Customer WHERE customer_id=?"
        );

        stmt.setInt(1, Integer.parseInt(req.getParameter("id")));
        stmt.executeUpdate();

        res.getWriter().write("DELETED");
    }

    // ================= ORDERS =================

    private void getAllOrders(HttpServletResponse res) throws Exception {

        Connection conn = DBConnection.getConnection();

       String q =
        "SELECT o.order_id, " +
        "c.cust_f_name, " +
        "s.status_text, " +
        "st.staff_f_name AS delivery_name " +

        "FROM Orders o " +
        "JOIN Customer c ON o.customer_id = c.customer_id " +
        "JOIN Package p ON p.order_id = o.order_id " +
        "LEFT JOIN Delivery d ON d.package_id = p.package_id " +
        "LEFT JOIN Staff st ON d.staff_id = st.staff_id " +

        "JOIN Package_Status ps ON ps.package_id = p.package_id " +
        "JOIN Status s ON ps.status_id = s.status_id";

        ResultSet rs = conn.prepareStatement(q).executeQuery();

        StringBuilder json = new StringBuilder("[");

       while (rs.next()) {
         json.append("{")
        .append("\"id\":").append(rs.getInt("order_id")).append(",")
        .append("\"customer\":\"").append(rs.getString("cust_f_name")).append("\",")
        .append("\"status\":\"").append(rs.getString("status_text")).append("\",")

        // 🔥 السطر الجديد
        .append("\"delivery\":\"")
        .append(rs.getString("delivery_name") == null ? "Not Assigned" : rs.getString("delivery_name"))
        .append("\"")

        .append("},");
}

        json.append("]");
        res.getWriter().write(json.toString().replace(",]", "]"));
    }

   private void updateOrder(HttpServletRequest req, HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();

    String q = "UPDATE Package_Status ps " +
            "JOIN Package p ON ps.package_id = p.package_id " +
            "SET ps.status_id = (SELECT status_id FROM Status WHERE status_text=?), " +
            "ps.update_date = NOW(6) " +
            "WHERE p.order_id=?";

    PreparedStatement stmt = conn.prepareStatement(q);

    stmt.setString(1, req.getParameter("status"));
    stmt.setInt(2, Integer.parseInt(req.getParameter("id")));

    stmt.executeUpdate();

    res.getWriter().write("UPDATED");
}


private void getPendingVehicles(HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();

    String q = "SELECT plate_number, type, capacity FROM Vehicle WHERE status = 'PENDING'";

    ResultSet rs = conn.prepareStatement(q).executeQuery();

    StringBuilder json = new StringBuilder("[");

    while (rs.next()) {
        json.append("{")
            .append("\"plate\":\"").append(rs.getString("plate_number")).append("\",")
            .append("\"type\":\"").append(rs.getString("type")).append("\",")
            .append("\"capacity\":").append(rs.getInt("capacity"))
            .append("},");
    }

    json.append("]");
    res.getWriter().write(json.toString().replace(",]", "]"));
}
private void approveVehicle(HttpServletRequest req, HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();

    String plate = req.getParameter("plate");

    PreparedStatement stmt = conn.prepareStatement(
        "UPDATE Vehicle SET status='APPROVED' WHERE plate_number=?"
    );

    stmt.setString(1, plate);
    stmt.executeUpdate();

    res.getWriter().write("APPROVED");
}
private void rejectVehicle(HttpServletRequest req, HttpServletResponse res) throws Exception {

    Connection conn = DBConnection.getConnection();

    String plate = req.getParameter("plate");

    PreparedStatement stmt = conn.prepareStatement(
        "UPDATE Vehicle SET status='REJECTED' WHERE plate_number=?"
    );  

    stmt.setString(1, plate);
    stmt.executeUpdate();

    res.getWriter().write("REJECTED");
}
}