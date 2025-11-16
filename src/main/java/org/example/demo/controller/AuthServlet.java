package org.example.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.example.demo.dao.AccountDAO;
import org.example.demo.dao.CartDAO;
import org.example.demo.dao.UserDAO;
import org.example.demo.dao.WarehouseStaffDAO;
import org.example.demo.model.Account;
import org.example.demo.model.User;
import org.example.demo.utils.PasswordHasher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private AccountDAO accountDAO = new AccountDAO();
    private UserDAO userDAO = new UserDAO();
    private WarehouseStaffDAO warehouseStaffDAO = new WarehouseStaffDAO();
    private CartDAO cartDAO = new CartDAO();
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("login".equals(action)) {
            handleLogin(request, response);
        } else if ("register".equals(action)) {
            handleRegister(request, response);
        } else if ("logout".equals(action)) {
            handleLogout(request, response);
        }
    }

    private void handleLogin(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email"); // Ví dụ: "sophia.jones@example.com"
        String password = request.getParameter("password");

        User user = userDAO.findByEmail(email);

        if (user != null) {

            Account account = accountDAO.findById(user.getAccountId());

            if (account != null && PasswordHasher.verifyPassword(password, account.getPassword())) {

                HttpSession session = request.getSession();
                session.setAttribute("userId", user.getId());
                session.setAttribute("email", user.getEmail());

                String role = determineRole(user.getId());
                session.setAttribute("role", role);

                if ("warehouse".equals(role)) {
                    response.sendRedirect(request.getContextPath() + "/admin/menu.jsp");
                } else {
                    long cartId = cartDAO.getOrCreateCartIdByCustomerId(user.getId());
                    session.setAttribute("cartId", cartId);
                    response.sendRedirect(request.getContextPath() + "/customer/homepage.jsp");
                }
                return;
            }
        }

        response.sendRedirect(request.getContextPath() + "/login.jsp?error=invalid");
    }

    private void handleRegister(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String fullname = request.getParameter("fullname");
        String password = request.getParameter("password");
        String passwordConfirm = request.getParameter("passwordConfirm");

        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/register.jsp?error=empty");
            return;
        }

        if (!password.equals(passwordConfirm)) {
            response.sendRedirect(request.getContextPath() + "/register.jsp?error=mismatch");
            return;
        }

        if (userDAO.findByEmail(email) != null) {
            response.sendRedirect(request.getContextPath() + "/register.jsp?error=exists");
            return;
        }

        String hashedPassword = PasswordHasher.hashPassword(password);
        long accountId = accountDAO.createAccount(email, hashedPassword);

        if (accountId > 0) {
            long userId = userDAO.createUser(email, accountId);
            if (userId > 0) {
                // Create customer
                userDAO.createCustomer(userId, fullname);
                response.sendRedirect(request.getContextPath() + "/login.jsp?register=success");
                return;
            }
        }

        response.sendRedirect(request.getContextPath() + "/register.jsp?error=failed");
    }

    private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession().invalidate();
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

    private String determineRole(long userId) {
        if (warehouseStaffDAO.isWarehouseStaff(userId)) {
            return "warehouse";
        }
        return "customer";
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("logout".equals(action)) {
            handleLogout(request, response);
        }
    }
}
