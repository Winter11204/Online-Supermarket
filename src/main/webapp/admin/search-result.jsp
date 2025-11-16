<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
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
    <title>Results - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #28a745 0%, #20c997 100%); }
        .table-container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            margin: 30px auto;
        }
        table { margin-top: 20px; }
        th { background-color: #28a745; color: white; }
        td { vertical-align: middle; }
        .btn-action {
            padding: 6px 12px;
            border-radius: 5px;
            font-size: 13px;
            margin: 5px;
        }
        .btn-edit {
            background-color: #ffc107;
            color: white;
            text-decoration: none;
        }
        .btn-edit:hover { color: white; }
        .btn-delete {
            background-color: #dc3545;
            color: white;
            text-decoration: none;
        }
        .btn-delete:hover { color: white; }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container">
        <span class="navbar-brand">⚙️ Admin</span>
        <div class="navbar-nav ms-auto">
            <a class="nav-link" href="${pageContext.request.contextPath}/admin/menu.jsp">Menu</a>
        </div>
    </div>
</nav>

<div class="container table-container">
    <h2>📋 Search Results</h2>

    <c:choose>
        <c:when test="${items != null && items.size() > 0}">
            <table class="table table-striped table-hover">
                <thead>
                <tr>
                    <th>#</th>
                    <th>ID</th>
                    <th>Item Name</th>
                    <th>Retail Price (VND)</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${items}" varStatus="status">
                    <tr>
                        <td>${status.index + 1}</td>
                        <td>${item.id}</td>
                        <td><strong>${item.name}</strong></td>
                        <td><fmt:formatNumber value="${item.retailPrice}" type="number" groupingUsed="true" maxFractionDigits="0"/></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/product?action=getForEdit&id=${item.id}" class="btn-action btn-edit">✏️ Edit</a>
                            <a href="${pageContext.request.contextPath}/admin/product?action=delete&id=${item.id}" class="btn-action btn-delete" onclick="return confirm('Are you sure you want to delete?')">🗑️ Delete</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            <a href="${pageContext.request.contextPath}/admin/menu.jsp" class="btn btn-secondary">← Back</a>
        </c:when>
        <c:otherwise>
            <div style="text-align: center; padding: 40px;">
                <h4>No items found!</h4>
                <a href="${pageContext.request.contextPath}/admin/menu.jsp" class="btn btn-secondary">← Back</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>