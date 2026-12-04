package com.smartlms.servlet;

import com.smartlms.dao.CourseDAO;
import com.smartlms.dao.UserDAO;
import com.smartlms.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/courses")
public class AdminCoursesServlet extends HttpServlet {
    private final CourseDAO courseDAO = new CourseDAO();
    private final UserDAO userDAO = new UserDAO();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!requireAdmin(req, resp)) return;
        try {
            req.setAttribute("courses", courseDAO.findAll());
            req.setAttribute("students", userDAO.findAllStudents());
            req.getRequestDispatcher("/WEB-INF/views/admin-courses.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Admin page failed", ex);
            resp.sendError(500, "Unable to load admin page.");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!requireAdmin(req, resp)) return;
        String action = req.getParameter("action");
        try {
            if ("add".equals(action)) {
                String title = clean(req.getParameter("title"));
                String description = clean(req.getParameter("description"));
                String instructor = clean(req.getParameter("instructor"));
                if (title.isBlank() || instructor.isBlank()) {
                    req.getSession().setAttribute("flash", "Course title and instructor are required.");
                } else {
                    courseDAO.create(title, description, instructor);
                    req.getSession().setAttribute("flash", "Course added successfully.");
                }
            } else if ("delete".equals(action)) {
                long id = Long.parseLong(req.getParameter("courseId"));
                courseDAO.delete(id);
                req.getSession().setAttribute("flash", "Course deleted.");
            } else {
                resp.sendError(400, "Unknown action."); return;
            }
            resp.sendRedirect(req.getContextPath() + "/admin/courses");
        } catch (NumberFormatException ex) {
            resp.sendError(400, "Invalid course ID.");
        } catch (SQLException ex) {
            getServletContext().log("Course update failed", ex);
            req.getSession().setAttribute("flash", "Database error while updating course.");
            resp.sendRedirect(req.getContextPath() + "/admin/courses");
        }
    }

    private boolean requireAdmin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/login"); return false; }
        if (!user.isAdmin()) { resp.sendError(403, "Admin access only."); return false; }
        return true;
    }
    private String clean(String s) { return s == null ? "" : s.trim(); }
}
