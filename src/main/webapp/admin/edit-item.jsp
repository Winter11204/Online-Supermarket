<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
    <title>Edit Item - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #28a745 0%, #20c997 100%); }
        .form-container {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            max-width: 700px;
            margin: 40px auto;
        }
        .form-title {
            text-align: center;
            margin-bottom: 30px;
            font-weight: 600;
            font-size: 28px;
            color: #333;
        }
        .form-section {
            margin-bottom: 30px;
            padding: 20px;
            background: #f8f9fa;
            border-radius: 8px;
        }
        .form-section h5 {
            margin-bottom: 15px;
            color: #666;
            font-weight: 600;
        }
        .form-control { border-radius: 8px; }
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

<div class="form-container">
    <h1 class="form-title">✏️ Edit Item Information</h1>

    <form method="POST" action="${pageContext.request.contextPath}/admin/product?action=update">
        <input type="hidden" name="id" value="${item.id}">

        <div class="form-section">
            <h5>Current Information</h5>
            <div class="row">
                <div class="col-md-6">
                    <p><strong>Name:</strong> ${item.name}</p>
                    <p><strong>Purchase Price:</strong> ${item.purchasePrice} VND</p>
                </div>
                <div class="col-md-6">
                    <p><strong>Retail Price:</strong> ${item.retailPrice} VND</p>
                    <p><strong>Quantity:</strong> ${item.quantity}</p>
                </div>
            </div>
        </div>

        <div class="form-section">
            <h5>Update New Information</h5>

            <div class="mb-3">
                <label class="form-label">Item Name</label>
                <input type="text" class="form-control" name="name" value="${item.name}" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Purchase Price (VND)</label>
                <input type="number" class="form-control" name="purchasePrice" step="0.01" value="${item.purchasePrice}" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Retail Price (VND)</label>
                <input type="number" class="form-control" name="retailPrice" step="0.01" value="${item.retailPrice}" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Description</label>
                <textarea class="form-control" name="descriptions" rows="3" required>${item.descriptions}</textarea>
            </div>

            <div class="mb-3">
                <label class="form-label">Quantity</label>
                <input type="number" class="form-control" name="quantity" value="${item.quantity}" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Supplier</label>
                <select class="form-control" name="supplierId" required>
                    <%--
                      Use JSTL to loop through the "suppliers" list sent from the Servlet
                      The "item" variable is also sent from the Servlet
                    --%>
                    <c:forEach var="supplier" items="${suppliers}">
                        <option value="${supplier.id}" ${supplier.id == item.supplierId ? 'selected' : ''}>
                                ${supplier.name}
                        </option>
                    </c:forEach>
                </select>
            </div>
        </div>

        <button type="submit" class="btn btn-success w-100">✓ Save Changes</button>
        <a href="${pageContext.request.contextPath}/admin/menu.jsp" class="btn btn-secondary w-100 mt-2">← Back</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>