package com.sat.tmf.servlets;

import java.io.IOException;
import java.util.List;

import com.sat.tmf.entity.Bookings;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UserHomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public UserHomeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//User user = (User)request.getAttribute("loggedinUser");
//		HttpSession session = request.getSession();
//		User user = (User)session.getAttribute("loggedinUser");
			
//		response.getWriter().append("<!DOCTYPE html>\r\n"
//				+ "<html>\r\n"
//				+ "<head>\r\n"
//				+ "<meta charset=\"ISO-8859-1\">\r\n"
//				+ "<title>Insert title here</title>\r\n"
//				+ "</head>\r\n"
//				+ "<body>\r\n"
//				+ "	<h1> User Home</h1>\r\n"
//				+ user.getUserName() + "<br/>"
//				+ user.getEmail() + "<br/>"
//				+ user.getContactNo() + "<br/>"
//				+ "	<form>\r\n"
//				+ "		<input type=\"submit\" value=\"Logout\" />\r\n"
//				+ "	</form>\r\n"
//				+ "</body>\r\n"
//				+ "</html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
	
	public List<Bookings> getAllUserBookings(int UserId, String userType){
		
		return null;
	}

}
