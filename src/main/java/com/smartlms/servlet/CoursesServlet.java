package com.smartlms.servlet;

import com.smartlms.dao.CourseDAO;
import com.smartlms.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/courses")
public class CoursesServlet extends HttpServlet {
    private final CourseDAO courseDAO = new CourseDAO();

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/login"); return; }
        try {
            req.setAttribute("courses", courseDAO.findAll());
            req.getRequestDispatcher("/WEB-INF/views/courses.jsp").forward(req, resp);
        } catch (SQLException ex) {
            getServletContext().log("Course listing failed", ex);
            resp.sendError(500, "Unable to load courses.");
        }
    }
}
