<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%
    // This login check remains, very good!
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
    <title>Shopping Cart - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        .cart-container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            margin: 30px auto;
        }
        table { margin-top: 20px; }
        th { background-color: #667eea; color: white; }
        td { vertical-align: middle; }
        .cart-summary {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-top: 30px;
        }
        .summary-row {
            display: flex;
            justify-content: space-between;
            font-size: 18px;
            margin: 10px 0;
            font-weight: 600;
        }
        .total { color: #667eea; font-size: 24px; }
        .empty-cart { text-align: center; padding: 60px 20px; }
        .btn-checkout {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
            padding: 12px 30px;
            font-weight: 600;
            border-radius: 8px;
            color: white;
            width: 100%;
            margin-top: 15px;
        }
        .btn-shopping {
            background-color: #6c757d;
            border: none;
            padding: 12px 30px;
            font-weight: 600;
            border-radius: 8px;
            color: white;
            width: 100%;
            margin-top: 10px;
        }
        .btn-shopping:hover { color: white; }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container">
        <span class="navbar-brand">🛒 Online Supermarket</span>
        <div class="navbar-nav ms-auto">
            <a class="nav-link" href="${pageContext.request.contextPath}/customer/homepage.jsp">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/customer/search-order.jsp">Search</a>
        </div>
    </div>
</nav>

<div class="container cart-container">
    <h2>🛒 Your Shopping Cart</h2>
    <c:choose>
        <c:when test="${cartItems != null && not empty cartItems}">
            <table class="table table-striped">
                <thead>
                <tr>
                    <th>#</th>
                    <th>Item Name</th>
                    <th>Price (VND)</th>
                    <th>Quantity</th>
                    <th>Total (VND)</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${cartItems}" varStatus="status">
                    <tr>
                        <td>${status.index + 1}</td>
                        <td>${item.itemName}</td>
                        <td><fmt:formatNumber value="${item.retailPrice}" type="number" groupingUsed="true" maxFractionDigits="0"/></td>
                        <td>${item.quantity}</td>

                        <td><fmt:formatNumber value="${item.retailPrice * item.quantity}" type="number" groupingUsed="true" maxFractionDigits="0"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>

            <div class="cart-summary">
                <div class="summary-row">
                    <span>Total:</span>

                    <span class="total"><fmt:formatNumber value="${cartTotal}" type="number" groupingUsed="true" maxFractionDigits="0"/> VND</span>
                </div>
            </div>

            <form method="POST" action="${pageContext.request.contextPath}/customer/order?action=save">
                <button type="submit" class="btn btn-checkout">✓ Save Order</button>
                <a href="${pageContext.request.contextPath}/customer/search-order.jsp" class="btn btn-shopping">← Continue Shopping</a>
            </form>
        </c:when>
        <c:otherwise>
            <div class="empty-cart">
                <h4>Cart is Empty</h4>
                <p>You haven't added any items to your cart yet.</p>
                <a href="${pageContext.request.contextPath}/customer/search-order.jsp" class="btn btn-primary btn-shopping">Start Shopping 🛍️</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>