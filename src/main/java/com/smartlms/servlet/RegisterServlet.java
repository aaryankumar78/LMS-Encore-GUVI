package com.smartlms.servlet;

import com.smartlms.dao.UserDAO;
import com.smartlms.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = clean(req.getParameter("name"));
        String email = clean(req.getParameter("email")).toLowerCase();
        String password = req.getParameter("password");
        if (name.isBlank() || email.isBlank() || password == null || password.length() < 8) {
            req.setAttribute("error", "Name/email required. Password must be at least 8 characters.");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            return;
        }
        try {
            userDAO.createStudent(name, email, PasswordUtil.hash(password));
            resp.sendRedirect(req.getContextPath() + "/login?registered=1");
        } catch (SQLException ex) {
            if ("23000".equals(ex.getSQLState())) {
                req.setAttribute("error", "This email is already registered.");
            } else {
                getServletContext().log("Registration failed", ex);
                req.setAttribute("error", "Registration failed. Check database configuration and try again.");
            }
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }

    private String clean(String value) { return value == null ? "" : value.trim(); }
}
