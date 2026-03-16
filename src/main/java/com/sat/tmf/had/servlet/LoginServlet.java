package com.sat.tmf.had.servlet;

import java.io.IOException;

import com.sat.tmf.had.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        UserDAO dao = new UserDAO();
        String role = dao.loginUser(email, password);
        if (role != null) {
            HttpSession session = request.getSession();
            session.setAttribute("userEmail", email);
            session.setAttribute("role", role);
            if (role.equals("CUSTOMER")) {
                response.sendRedirect("user_dashboard.html");
            } else if (role.equals("DRIVER")) {
                response.sendRedirect("driver_dashboard.html");
            }
        } else {
            response.sendRedirect("login.html");
        }
    }
}