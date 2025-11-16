package org.example.demo.controller;

import org.example.demo.dao.ItemDAO;
import org.example.demo.dao.SupplierDAO;
import org.example.demo.model.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.demo.model.Supplier;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/product")
public class ProductAdminServlet extends HttpServlet {
    private ItemDAO itemDAO = new ItemDAO();
    private SupplierDAO supplierDAO = new SupplierDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("getForEdit".equals(action)) {
            handleGetForEdit(request, response);
        } else {
            handleFind(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            handleAdd(request, response);
        } else if ("update".equals(action)) {
            handleUpdate(request, response);
        } else if ("delete".equals(action)) {
            handleDelete(request, response);
        }
    }

    private void handleFind(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String itemName = request.getParameter("itemName");
        List<Item> items = itemDAO.searchByName(itemName);
        request.setAttribute("items", items);
        request.getRequestDispatcher("/admin/search-result.jsp").forward(request, response);
    }

    private void handleAdd(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        double purchasePrice = Double.parseDouble(request.getParameter("purchasePrice"));
        double retailPrice = Double.parseDouble(request.getParameter("retailPrice"));
        String descriptions = request.getParameter("descriptions");
        long quantity = Long.parseLong(request.getParameter("quantity"));
        long supplierId = Long.parseLong(request.getParameter("supplierId"));

        Item item = new Item(name, purchasePrice, retailPrice, descriptions, quantity, supplierId);
        itemDAO.createItem(item);
        
        response.sendRedirect(request.getContextPath() + "/admin/menu.jsp?status=success");
    }

    private void handleGetForEdit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            long itemId = Long.parseLong(request.getParameter("id"));
            Item item = itemDAO.findById(itemId);

            List<Supplier> suppliers = supplierDAO.getAllSuppliers();

            if (item != null) {
                request.setAttribute("item", item);
                request.setAttribute("suppliers", suppliers); // <-- 2. Gửi danh sách suppliers
                request.getRequestDispatcher("/admin/edit-item.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/product?action=find&error=notfound");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/product?action=find&error=invalidid");
        }
    }

    private void handleUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long itemId = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        double purchasePrice = Double.parseDouble(request.getParameter("purchasePrice"));
        double retailPrice = Double.parseDouble(request.getParameter("retailPrice"));
        String descriptions = request.getParameter("descriptions");
        long quantity = Long.parseLong(request.getParameter("quantity"));
        long supplierId = Long.parseLong(request.getParameter("supplierId"));

        Item item = new Item(name, purchasePrice, retailPrice, descriptions, quantity, supplierId);
        item.setId(itemId);
        itemDAO.updateItem(item);
        
        response.sendRedirect(request.getContextPath() + "/admin/menu.jsp?status=success");
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long itemId = Long.parseLong(request.getParameter("id"));
        itemDAO.deleteItem(itemId);
        response.sendRedirect(request.getContextPath() + "/admin/menu.jsp?status=deleted");
    }
}
