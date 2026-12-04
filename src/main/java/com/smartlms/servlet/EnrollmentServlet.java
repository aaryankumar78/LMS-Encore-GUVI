package com.smartlms.servlet;

import com.smartlms.dao.EnrollmentDAO;
import com.smartlms.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/enroll")
public class EnrollmentServlet extends HttpServlet {
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/login"); return; }
        if (user.isAdmin()) { resp.sendError(403, "Admin accounts cannot enroll as students."); return; }
        try {
            long courseId = Long.parseLong(req.getParameter("courseId"));
            boolean added = enrollmentDAO.enroll(user.getId(), courseId);
            resp.sendRedirect(req.getContextPath() + "/dashboard?enrolled=" + (added ? "1" : "exists"));
        } catch (NumberFormatException ex) {
            resp.sendError(400, "Invalid course ID.");
        } catch (SQLException ex) {
            getServletContext().log("Enrollment failed", ex);
            resp.sendError(500, "Enrollment failed. Check database connection.");
        }
    }
}
