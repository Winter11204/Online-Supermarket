package org.example.demo.controller;

import org.example.demo.dao.ItemDAO;
import org.example.demo.model.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/customer/product")
public class ProductCustomerServlet extends HttpServlet {
    private ItemDAO itemDAO = new ItemDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("detail".equals(action)) {
            handleDetail(request, response);
        } else {
            handleSearch(request, response);
        }
    }

    private void handleSearch(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String itemName = request.getParameter("itemName");
        
        List<Item> items = new ArrayList<>();
        if (itemName != null && !itemName.trim().isEmpty()) {
            items = itemDAO.searchByName(itemName.trim());
        }
        
        request.setAttribute("items", items);
        request.setAttribute("searchKeyword", itemName != null ? itemName : "");
        request.getRequestDispatcher("/customer/search-result.jsp").forward(request, response);
    }

    private void handleDetail(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String idParam = request.getParameter("id");
            
            if (idParam == null || idParam.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/customer/search-order.jsp?error=invalid");
                return;
            }
            
            long itemId = Long.parseLong(idParam);
            Item item = itemDAO.findById(itemId);
            
            if (item != null) {
                request.setAttribute("item", item);
                request.getRequestDispatcher("/customer/product-detail.jsp").forward(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/customer/search-order.jsp?error=notfound");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/customer/search-order.jsp?error=invalid");
        }
    }
}
