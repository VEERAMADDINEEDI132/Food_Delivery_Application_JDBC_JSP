package com.tap.servlets;

import java.io.IOException;

import com.tap.model.User;
import com.tapdaoimpl.UserDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        HttpSession session = req.getSession();

        UserDAOImpl userDAO = new UserDAOImpl();

        // 🔥 Fetch from database
        User user = userDAO.getUserByUsernameAndPassword(username, password);

        if (user != null) {

            session.setAttribute("loggedUser", user);

            res.sendRedirect(req.getContextPath() + "/restaurant");

        } else {

            res.sendRedirect(req.getContextPath()
                    + "/login.jsp?error=Invalid+Credentials");
        }
    }
}
