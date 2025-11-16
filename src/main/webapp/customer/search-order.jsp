<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
    <title>Search - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        .search-container {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            max-width: 600px;
            margin: 60px auto;
        }
        .search-title {
            text-align: center;
            margin-bottom: 30px;
            color: #333;
            font-weight: 600;
            font-size: 28px;
        }
        .form-control { border-radius: 8px; padding: 12px; }
        .btn-search {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            padding: 12px 30px;
            font-weight: 600;
            border-radius: 8px;
            width: 100%;
            color: white;
        }
        .btn-back {
            background-color: #6c757d;
            border: none;
            padding: 12px 30px;
            font-weight: 600;
            border-radius: 8px;
            width: 100%;
            color: white;
            margin-top: 10px;
        }
        .btn-back:hover { color: white; }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container">
        <span class="navbar-brand">🛒 Online Supermarket</span>
        <div class="navbar-nav ms-auto">
            <a class="nav-link" href="${pageContext.request.contextPath}/customer/homepage.jsp">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/customer/cart.jsp">Cart</a>
        </div>
    </div>
</nav>

<div class="search-container">
    <h1 class="search-title">🔍 Search Items</h1>
    <form method="GET" action="${pageContext.request.contextPath}/customer/product?action=search">
        <div class="mb-3">
            <label class="form-label">Item Name</label>
            <input type="text" class="form-control" name="itemName" placeholder="Enter item name..." required>
        </div>
        <button type="submit" class="btn btn-search">Search</button>
        <a href="${pageContext.request.contextPath}/customer/cart.jsp" class="btn btn-light text-dark btn-back">🛒 Go to Cart</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>