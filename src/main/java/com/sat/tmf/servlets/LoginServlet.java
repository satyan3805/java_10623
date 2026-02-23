package com.sat.tmf.servlets;

import java.io.IOException;

import com.sat.tmf.entity.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		Cookie ck[] = request.getCookies();
		String userName = null;
		if(ck[1].getName().equals("uname")) {
			userName = ck[1].getValue();
		}
		User user = new User(userName, "Client", "", "");
		request.setAttribute("loggedinUser", user);
		RequestDispatcher rd=request.getRequestDispatcher("UserHomeServlet");
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String uname = request.getParameter("user_name");
		String password = request.getParameter("password");
		
		Cookie ck=new Cookie("uname",uname);//creating cookie object  
		response.addCookie(ck);//adding cookie in the response  
		
		
		if(uname.equals("admin") && password.equals("admin")) {
			
			System.out.println("Admin login success");
			RequestDispatcher rd=request.getRequestDispatcher("AdminDashboardServlet");
			User adminUser = new User("ADMIN", "Administrator", "989898", "admin@xyz.com");
			
			request.setAttribute("loggedinUser", adminUser);
			
			rd.forward(request, response);
		}else {
			if(uname.equals(password)) {
				System.out.println("User Login Success");
				User user = new User(uname, "Client", "76767676", "client@xyz.com");
				request.setAttribute("loggedinUser", user);
				RequestDispatcher rd=request.getRequestDispatcher("UserHomeServlet");
				
				rd.forward(request, response);
			}else {
				System.out.println("login failed");
				response.sendRedirect("login.html");
			}
		}
		//doGet(request, response);
	}

}
