package com.example.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/addStudent")
public class AddController extends HttpServlet {

    private static final String DB_URL  = "jdbc:mysql://localhost:3306/Student";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "learn";
    private static final String DRIVER  = "com.mysql.cj.jdbc.Driver";
    // -----------------------------------

    private Connection conn;

    @Override
    public void init() throws ServletException {
        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (Exception e) {
            throw new ServletException("DB init failed", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String rollStr = req.getParameter("rollNo");
        String name    = req.getParameter("name");
        String cls     = req.getParameter("student_class");

        if (rollStr == null || rollStr.isEmpty() || name == null || name.isEmpty() || cls == null || cls.isEmpty()) {
            req.setAttribute("error", "All fields are required.");
            req.getRequestDispatcher("/AddStudent.jsp").forward(req, resp);
            return;
        }

        try {
            int roll = Integer.parseInt(rollStr);
            String sql = "INSERT INTO studentdata (roll_no, name, `student_class`) VALUES (?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, roll);
                ps.setString(2, name);
                ps.setString(3, cls);
                ps.executeUpdate();
            }
            resp.sendRedirect(req.getContextPath() + "/students");
        } catch (NumberFormatException nfe) {
            req.setAttribute("error", "Roll number must be a valid integer.");
            req.getRequestDispatcher("/AddStudent.jsp").forward(req, resp);
        } catch (SQLException se) {
            req.setAttribute("error", "Database error: " + se.getMessage());
            req.getRequestDispatcher("/AddStudent.jsp").forward(req, resp);
        }
    }

    @Override
    public void destroy() {
        try { if (conn != null && !conn.isClosed()) conn.close(); } catch (Exception ignored) {}
    }
}
