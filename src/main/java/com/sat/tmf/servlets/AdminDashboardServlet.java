package com.sat.tmf.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminDashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public AdminDashboardServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		User admin = (User)request.getAttribute("loggedinUser");
//		System.out.println(request.getParameter("user_name"));
//		System.out.println(request.getParameter("password"));
//		response.getWriter().append("<!DOCTYPE html>\r\n"
//				+ "<html>\r\n"
//				+ "\r\n"
//				+ "<head>\r\n"
//				+ "	<meta charset=\"ISO-8859-1\">\r\n"
//				+ "	<title>Insert title here</title>\r\n"
//				+ "</head>\r\n"
//				+ "\r\n"
//				+ "<body>\r\n"
//				+ "	<h1> Admin Dashboard</h1>\r\n"
//				+ admin.getUserName() + "<br/>"
//				+ admin.getEmail() + "<br/>"
//				+ admin.getContactNo() + "<br/>"
//				+ "	<form>\r\n"
//				+ "		<input type=\"submit\" value=\"Logout\" />\r\n"
//				+ "	</form>\r\n"
//				+ "</body>\r\n"
//				+ "\r\n"
//				+ "</html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
