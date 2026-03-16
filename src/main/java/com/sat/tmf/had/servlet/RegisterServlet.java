package com.sat.tmf.had.servlet;

import java.io.IOException;

import com.sat.tmf.had.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        UserDAO dao = new UserDAO();

        boolean success = dao.registerUser(name, email, phone, password, role);

        if (success) {
            response.sendRedirect("registration.jsp?regStatus=SUCCESS");
        } else {
            response.getWriter().println("Registration Failed");

        }
    }
}