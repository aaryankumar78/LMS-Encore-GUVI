package com.smartlms.servlet;

import com.smartlms.dao.UserDAO;
import com.smartlms.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/students")
public class AdminStudentsServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/login"); return; }
        if (!user.isAdmin()) { resp.sendError(403, "Admin access only."); return; }
        try {
            req.setAttribute("students", userDAO.findAllStudents());
            req.getRequestDispatcher("/WEB-INF/views/admin-students.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Student list failed", ex);
            resp.sendError(500, "Unable to load students.");
        }
    }
}
