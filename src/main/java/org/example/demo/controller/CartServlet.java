package org.example.demo.controller;

import org.example.demo.dao.CartDAO;
import org.example.demo.dao.ItemDAO;
import org.example.demo.model.CartItem;
import org.example.demo.model.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/customer/cart")
public class CartServlet extends HttpServlet {
    private ItemDAO itemDAO = new ItemDAO();
    private CartDAO cartDAO = new CartDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            handleAddToCart(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("view".equals(action) || action == null) {
            handleViewCart(request, response);
        }
    }

    private void handleAddToCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        try {
            long itemId = Long.parseLong(request.getParameter("itemId"));
            long quantity = Long.parseLong(request.getParameter("quantity"));
            Long cartId = (Long) session.getAttribute("cartId");

            if (cartId == null) {
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                return;
            }

            Item item = itemDAO.findById(itemId);
            if (item != null) {
                cartDAO.addItemToCart(cartId, itemId, item.getRetailPrice(), quantity);
            }

            response.sendRedirect(request.getContextPath() + "/customer/cart?action=view");

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/customer/homepage.jsp?error=invalid");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void handleViewCart(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Long cartId = (Long) session.getAttribute("cartId");

        if (cartId == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        List<CartItem> cartItems = cartDAO.getCartItems(cartId);

        request.setAttribute("cartItems", cartItems);

        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getRetailPrice() * item.getQuantity();
        }
        request.setAttribute("cartTotal", total);

        request.getRequestDispatcher("/customer/cart.jsp").forward(request, response);
    }
}
