<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%
    Long userId = (Long) session.getAttribute("userId");
    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Results - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        .table-container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            margin: 30px auto;
        }
        table { margin-top: 20px; }
        th { background-color: #667eea; color: white; }
        td { vertical-align: middle; }
        .btn-detail {
            background-color: #007bff;
            color: white;
            text-decoration: none;
            padding: 6px 12px;
            border-radius: 5px;
            font-size: 13px;
        }
        .btn-detail:hover { color: white; background-color: #0056b3; }
        .no-result { text-align: center; padding: 40px; color: #999; }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container">
        <span class="navbar-brand">🛒 Online Supermarket</span>
        <div class="navbar-nav ms-auto">
            <a class="nav-link" href="${pageContext.request.contextPath}/customer/homepage.jsp">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/customer/search-order.jsp">Search</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/customer/cart.jsp">Cart</a>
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
                    <th>Item Name</th>
                    <th>Price (VND)</th>
                    <th>Description</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${items}" varStatus="status">
                    <tr>
                        <td>${status.index + 1}</td>
                        <td><strong>${item.name}</strong></td>
                        <td><fmt:formatNumber value="${item.retailPrice}" type="number" groupingUsed="true" maxFractionDigits="0"/></td>
                        <td>${item.descriptions}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/customer/product?action=detail&id=${item.id}" class="btn-detail">View Detail</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            <div style="text-align: center; margin-top: 20px;">
                <a href="${pageContext.request.contextPath}/customer/search-order.jsp" class="btn btn-secondary">← Back</a>
                <a href="${pageContext.request.contextPath}/customer/cart.jsp" class="btn btn-success">View Cart 🛒</a>
            </div>
        </c:when>
        <c:otherwise>
            <div class="no-result">
                <h4>No items found!</h4>
                <p>Please try searching again.</p>
                <a href="${pageContext.request.contextPath}/customer/search-order.jsp" class="btn btn-primary">← Back</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>