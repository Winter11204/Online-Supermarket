<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
    <title>Item Detail - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        .detail-container {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            margin: 30px auto;
            max-width: 800px;
        }
        .item-image {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            height: 300px;
            display: flex;
            align-items: center;
            justify-content: center;
            border-radius: 10px;
            color: white;
            font-size: 80px;
        }
        .item-info {
            margin-top: 30px;
        }
        .item-name {
            font-size: 32px;
            font-weight: 700;
            margin-bottom: 15px;
            color: #333;
        }
        .item-price {
            font-size: 28px;
            color: #667eea;
            font-weight: 700;
            margin-bottom: 20px;
        }
        .item-description {
            font-size: 16px;
            color: #555;
            line-height: 1.6;
            margin-bottom: 30px;
        }
        .quantity-input {
            max-width: 150px;
        }
        .btn-add-cart {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            padding: 15px 40px;
            font-weight: 600;
            border-radius: 8px;
            color: white;
            font-size: 16px;
        }
        .btn-add-cart:hover { color: white; }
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

<div class="detail-container">
    <div class="row">
        <div class="col-md-6">
            <div class="item-image">📦</div>
        </div>
        <div class="col-md-6">
            <div class="item-info">
                <h1 class="item-name">${item.name}</h1>
                <div class="item-price">
                    <fmt:formatNumber value="${item.retailPrice}" type="number" groupingUsed="true" maxFractionDigits="0"/> VND
                </div>
                <div class="item-description">
                    <strong>Description:</strong><br>
                    ${item.descriptions}
                </div>

                <form method="POST" action="${pageContext.request.contextPath}/customer/cart?action=add">
                    <div class="mb-3">
                        <label class="form-label">Quantity</label>
                        <input type="number" class="form-control quantity-input" name="quantity" value="1" min="1" max="${item.quantity}" required>
                    </div>
                    <input type="hidden" name="itemId" value="${item.id}">

                    <c:if test="${item.quantity > 0}">
                        <button type="submit" class="btn btn-add-cart">🛒 Add to Cart</button>
                    </c:if>
                    <c:if test="${item.quantity <= 0}">
                        <button type="button" class="btn btn-secondary" disabled>Out of Stock</button>
                    </c:if>
                </form>

                <a href="${pageContext.request.contextPath}/customer/search-order.jsp" class="btn btn-light text-dark mt-3">← Back</a>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>