package org.example.demo.controller;

import org.example.demo.dao.CartDAO;
import org.example.demo.dao.OrderDAO;
import org.example.demo.model.CartItem;
import org.example.demo.model.Order;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/customer/order")
public class OrderServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    private CartDAO cartDAO = new CartDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("save".equals(action)) {
            try {
                handleSaveOrder(request, response);
            } catch (SQLException e) {
                throw new ServletException("Lỗi CSDL khi lưu đơn hàng", e);
            }
        }
    }

    private void handleSaveOrder(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        HttpSession session = request.getSession();
        Long userId = (Long) session.getAttribute("userId");
        Long cartId = (Long) session.getAttribute("cartId");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        if (cartId == null) {
            response.sendRedirect(request.getContextPath() + "/customer/cart?action=view&error=notfound");
            return;
        }

        List<CartItem> cartItems = cartDAO.getCartItems(cartId);

        if (cartItems == null || cartItems.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/customer/cart?action=view&error=empty");
            return;
        }

        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getRetailPrice() * item.getQuantity();
        }

        cartDAO.updateCartTotal(cartId, total);

        for (CartItem item : cartItems) {
            orderDAO.updateItemQuantity(item.getItemId(), item.getQuantity());
        }

        long salesStaffId = orderDAO.getRandomSalesStaffId();

        if (salesStaffId == -1) {
            response.sendRedirect(request.getContextPath() + "/customer/cart?action=view&error=nostaff");
            return;
        }

        Order order = new Order(cartId, userId, total, 0, salesStaffId);

        long orderId = orderDAO.createOrder(order);

        if (orderId > 0) {

            cartDAO.updateCartStatus(cartId, "COMPLETED");

            long newCartId = cartDAO.createCart(userId);
            session.setAttribute("cartId", newCartId);

            response.sendRedirect(request.getContextPath() + "/customer/homepage.jsp?order=success");
        } else {
            response.sendRedirect(request.getContextPath() + "/customer/cart?action=view&error=failed");
        }
    }
}