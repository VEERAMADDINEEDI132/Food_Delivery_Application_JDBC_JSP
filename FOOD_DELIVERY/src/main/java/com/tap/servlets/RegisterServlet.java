package com.tap.servlets;

import java.io.IOException;

import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String fullname = req.getParameter("fullname");
        String email = req.getParameter("email");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        // Password validation
        if (!password.equals(confirmPassword)) {
            res.sendRedirect(req.getContextPath() +
                    "/register.jsp?error=Passwords+do+not+match");
            return;
        }

        // ✅ CREATE USER OBJECT
        User user = new User();
        user.setUserId(2); // dummy id
        user.setUserName(username);
        user.setPassword(password);

        // ✅ STORE IN SESSION (THIS WAS MISSING)
        HttpSession session = req.getSession();
        session.setAttribute("registeredUser", user);

        // Redirect to login page
        res.sendRedirect(req.getContextPath() +
                "/login.jsp?success=Registration+Successful");
    }
}
