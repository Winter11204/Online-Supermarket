<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    Long userId = (Long) session.getAttribute("userId");
    String role = (String) session.getAttribute("role");
    if (userId == null || !"warehouse".equals(role)) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Item Management - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #28a745 0%, #20c997 100%); }
        .menu-container {
            background: white;
            padding: 60px 20px;
            text-align: center;
            margin: 60px auto;
            max-width: 800px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
        }
        .menu-title {
            font-size: 36px;
            font-weight: 700;
            margin-bottom: 40px;
            color: #333;
        }
        .btn-menu {
            padding: 20px 40px;
            font-size: 18px;
            font-weight: 600;
            border-radius: 50px;
            margin: 15px;
            width: 200px;
            transition: transform 0.2s;
        }
        .btn-menu:hover {
            transform: translateY(-3px);
        }
        .btn-add { background: linear-gradient(135deg, #28a745 0%, #20c997 100%); color: white; }
        .btn-edit { background: linear-gradient(135deg, #ffc107 0%, #ff9800 100%); color: white; }
        .btn-delete { background: linear-gradient(135deg, #dc3545 0%, #c82333 100%); color: white; }
        .success-msg {
            background-color: #d4edda;
            border: 1px solid #c3e6cb;
            color: #155724;
            padding: 12px;
            border-radius: 5px;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container">
        <span class="navbar-brand">⚙️ Admin - Online Supermarket</span>
        <div class="navbar-nav ms-auto">
            <a class="nav-link btn btn-outline-light btn-sm" href="${pageContext.request.contextPath}/auth?action=logout">Logout</a>
        </div>
    </div>
</nav>

<div class="menu-container">
    <h1 class="menu-title">📋 Item Management</h1>

    <%
        String status = request.getParameter("status");
        if ("success".equals(status)) {
    %>
    <div class="success-msg">✓ Operation successful!</div>
    <%
    } else if ("deleted".equals(status)) {
    %>
    <div class="success-msg">✓ Item deleted successfully!</div>
    <%
        }
    %>

    <div style="display: flex; justify-content: center; flex-wrap: wrap;">
        <a href="${pageContext.request.contextPath}/admin/add-item.jsp" class="btn btn-menu btn-add">➕ Add Item</a>
        <a href="${pageContext.request.contextPath}/admin/find-item.jsp?action=edit" class="btn btn-menu btn-edit">✏️ Edit Item</a>
        <a href="${pageContext.request.contextPath}/admin/find-item.jsp?action=delete" class="btn btn-menu btn-delete">🗑️ Delete Item</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>