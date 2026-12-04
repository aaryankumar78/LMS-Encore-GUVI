<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List,com.smartlms.model.Course,com.smartlms.model.User" %>
<%
  User currentUser = (User) session.getAttribute("user");
  List<Course> courses = (List<Course>) request.getAttribute("courses");
  List<Course> enrolledCourses = (List<Course>) request.getAttribute("enrolledCourses");
%>
<!doctype html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Dashboard · Smart LMS</title><link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css"></head>
<body><header class="topbar"><a class="brand" href="${pageContext.request.contextPath}/">Smart LMS</a><nav><a href="${pageContext.request.contextPath}/courses">All courses</a><a href="${pageContext.request.contextPath}/logout">Log out</a></nav></header><main class="page">
<p class="eyebrow">STUDENT DASHBOARD</p><h1 class="page-title"><%= request.getAttribute("greeting") %></h1><p class="muted">Browse courses and keep track of what you have joined.</p>
<% if ("1".equals(request.getParameter("enrolled"))) { %><div class="success">You are enrolled in the course.</div><% } else if ("exists".equals(request.getParameter("enrolled"))) { %><div class="success">You are already enrolled in that course.</div><% } %>
<div class="section-head"><h2>My enrolled courses</h2><a href="${pageContext.request.contextPath}/courses">Browse all →</a></div>
<% if (enrolledCourses == null || enrolledCourses.isEmpty()) { %><div class="empty">You have not enrolled in any course yet. Choose a course below to get started.</div><% } else { %><div class="course-grid"><% for (Course c : enrolledCourses) { %><article><div class="course-icon teal">✓</div><h3><%= c.getTitle() %></h3><p><%= c.getDescription() == null ? "" : c.getDescription() %></p><span>Instructor: <%= c.getInstructor() %></span></article><% } %></div><% } %>
<div class="section-head"><h2>Explore courses</h2></div><div class="course-grid"><% for (Course c : courses) { %><article><div class="course-icon">L</div><h3><%= c.getTitle() %></h3><p><%= c.getDescription() == null ? "" : c.getDescription() %></p><span>Instructor: <%= c.getInstructor() %></span><form method="post" action="${pageContext.request.contextPath}/enroll"><input type="hidden" name="courseId" value="<%= c.getId() %>"><button class="button small-button" type="submit">Enroll</button></form></article><% } %></div></main><footer>Smart LMS · Academic project</footer></body></html>
