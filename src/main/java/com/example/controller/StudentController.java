package com.example.controller;

import com.example.bean.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.RequestDispatcher;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/students")
public class StudentController extends HttpServlet {

    private static final String DB_URL  =
            "jdbc:mysql://localhost:3306/Student";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "learn";
    private static final String DRIVER  = "com.mysql.cj.jdbc.Driver";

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
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Student> students = new ArrayList<>();
        String sql = "SELECT roll_no, name, `student_class` FROM studentdata ORDER BY roll_no";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int roll = rs.getInt("roll_no");
                String name = rs.getString("name");
                String cls  = rs.getString("student_class");
                students.add(new Student(roll, name, cls));
            }
        } catch (SQLException se) {
            req.setAttribute("error", "Database error: " + se.getMessage());
        }

        req.setAttribute("students", students);
        RequestDispatcher rd = req.getRequestDispatcher("/Students.jsp");
        rd.forward(req, resp);
    }

    @Override
    public void destroy() {
        try { if (conn != null && !conn.isClosed()) conn.close(); } catch (Exception ignored) {}
    }
}
