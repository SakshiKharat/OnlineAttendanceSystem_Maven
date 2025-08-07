package com.attendance;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                HttpSession session = request.getSession();
                session.setAttribute("email", email);
                session.setAttribute("role", role);
                switch (role) {
                    case "admin":
                        response.sendRedirect("jsp/dashboard_admin.jsp");
                        break;
                    case "faculty":
                        response.sendRedirect("jsp/dashboard_faculty.jsp");
                        break;
                    case "student":
                        response.sendRedirect("jsp/dashboard_student.jsp");
                        break;
                }
            } else {
                request.setAttribute("error", "Invalid credentials");
                request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
