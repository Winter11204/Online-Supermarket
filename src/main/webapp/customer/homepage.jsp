<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    Long userId = (Long) session.getAttribute("userId");
    String email = (String) session.getAttribute("email");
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
    <title>Home - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        .navbar-brand { font-weight: 700; font-size: 24px; }
        .hero {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 80px 20px;
            text-align: center;
        }
        .hero h1 { font-size: 48px; font-weight: 700; margin-bottom: 20px; }
        .hero p { font-size: 18px; margin-bottom: 30px; }
        .btn-action {
            padding: 15px 40px;
            font-size: 16px;
            font-weight: 600;
            border-radius: 50px;
            margin: 10px;
            transition: transform 0.2s;
        }
        .btn-action:hover {
            transform: translateY(-3px);
        }
        .btn-primary { background-color: #fff; color: #667eea; border: none; }
        .btn-primary:hover { color: #667eea; }
        .btn-success { background-color: #28a745; }
        .features {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 30px;
            margin-top: 40px;
        }
        .feature-card {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            text-align: center;
        }
        .feature-card i { font-size: 48px; margin-bottom: 15px; }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container">
        <span class="navbar-brand">🛒 Online Supermarket</span>
        <div class="navbar-nav ms-auto">
            <span class="nav-item nav-link text-white">Welcome: <%= email %></span>
            <a class="nav-link btn btn-outline-light btn-sm ms-2" href="${pageContext.request.contextPath}/auth?action=logout">Logout</a>
        </div>
    </div>
</nav>

<div class="hero">
    <h1>Welcome to the Online Supermarket</h1>
    <p>Discover thousands of high-quality items at the best prices</p>

    <%
        String orderSuccess = request.getParameter("order");
        if ("success".equals(orderSuccess)) {
    %>
    <div class="alert alert-success" role="alert" style="margin: 20px auto; max-width: 600px;">
        ✓ Order successful! Thank you for shopping.
    </div>
    <%
        }
    %>

    <a href="${pageContext.request.contextPath}/customer/search-order.jsp" class="btn btn-action btn-primary">🛍️ Start Shopping</a>
    <a href="${pageContext.request.contextPath}/customer/cart.jsp" class="btn btn-action btn-success">🛒 View Cart</a>
</div>

<div class="container mt-5 mb-5">
    <h2 style="text-align: center; margin-bottom: 40px;">Why Choose Us?</h2>
    <div class="features">
        <div class="feature-card">
            <div style="font-size: 48px;">✓</div>
            <h4>Wide Variety of Items</h4>
            <p>Thousands of quality items from reputable suppliers</p>
        </div>
        <div class="feature-card">
            <div style="font-size: 48px;">💰</div>
            <h4>Competitive Prices</h4>
            <p>Always the best deals for customers</p>
        </div>
        <div class="feature-card">
            <div style="font-size: 48px;">🚚</div>
            <h4>Fast Delivery</h4>
            <p>Nationwide delivery in 24-48 hours</p>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>