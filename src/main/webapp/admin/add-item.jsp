<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="org.example.demo.dao.SupplierDAO" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.demo.model.Supplier" %>
<%
    Long userId = (Long) session.getAttribute("userId");
    String role = (String) session.getAttribute("role");
    if (userId == null || !"warehouse".equals(role)) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    SupplierDAO supplierDAO = new SupplierDAO();
    List<Supplier> suppliers = supplierDAO.getAllSuppliers();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Item - Online Supermarket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .navbar { background: linear-gradient(135deg, #28a745 0%, #20c997 100%); }
        .form-container {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            max-width: 600px;
            margin: 40px auto;
        }
        .form-title {
            text-align: center;
            margin-bottom: 30px;
            font-weight: 600;
            font-size: 28px;
            color: #333;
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
    <h1 class="form-title">➕ Add New Item</h1>

    <form method="POST" action="${pageContext.request.contextPath}/admin/product?action=add">
        <div class="mb-3">
            <label class="form-label">Item Name</label>
            <input type="text" class="form-control" name="name" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Purchase Price (VND)</label>
            <input type="number" class="form-control" name="purchasePrice" step="0.01" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Retail Price (VND)</label>
            <input type="number" class="form-control" name="retailPrice" step="0.01" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Description</label>
            <textarea class="form-control" name="descriptions" rows="3" required></textarea>
        </div>

        <div class="mb-3">
            <label class="form-label">Quantity</label>
            <input type="number" class="form-control" name="quantity" value="0" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Supplier</label>
            <select class="form-control" name="supplierId" required>
                <option value="">-- Select Supplier --</option>
                <%
                    for (Supplier supplier : suppliers) {
                %>
                <option value="<%= supplier.getId() %>"><%= supplier.getName() %></option>
                <%
                    }
                %>
            </select>
        </div>

        <button type="submit" class="btn btn-success w-100">✓ Add Item</button>
        <a href="${pageContext.request.contextPath}/admin/menu.jsp" class="btn btn-secondary w-100 mt-2">← Back</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>