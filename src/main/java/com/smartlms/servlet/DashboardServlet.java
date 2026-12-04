package com.smartlms.servlet;

import com.smartlms.dao.CourseDAO;
import com.smartlms.dao.EnrollmentDAO;
import com.smartlms.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/login"); return; }
        if (user.isAdmin()) { resp.sendRedirect(req.getContextPath() + "/admin/courses"); return; }
        try {
            req.setAttribute("courses", courseDAO.findAll());
            req.setAttribute("enrolledCourses", enrollmentDAO.findCoursesForUser(user.getId()));
            req.setAttribute("greeting", user.getDashboardGreeting());
            req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Dashboard load failed", ex);
            resp.sendError(500, "Unable to load dashboard. Check database settings.");
        }
    }
}
