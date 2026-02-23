package com.sat.tmf.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class TestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public TestServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		System.out.println("This is a doGet of TestServlet");
		String op = request.getParameter("op");
		int result=0;
		if(null != op && op.equals("add")) {
			result = Integer.parseInt(request.getParameter("num1")) +Integer.parseInt(request.getParameter("num2"));
			System.out.println(result);
		}else {
			System.out.println(request.getParameter("num1"));
			System.out.println(request.getParameter("num2"));
		}
		
		response.getWriter().append("<!DOCTYPE html>\r\n"
				+ "<html>\r\n"
				+ "<head>\r\n"
				+ "<meta charset=\"ISO-8859-1\">\r\n"
				+ "<title>Insert title here</title>\r\n"
				+ "</head>\r\n"
				+ "<body>\r\n"
				+ "	<h1>this is a Start page of Hire A Driver</h1>\r\n"
				+ "	\r\n"
				+ "	<form action=\"http://localhost:8082/HireADriver/test\" method=\"get\">\r\n"
				+ "		Num1 : <input name=\"num1\" type=\"text\" />\r\n"
				+ "		Num2 : <input name=\"num2\" type=\"text\" />\r\n"
				+ "		<input type=\"submit\" />\r\n"
				+ "	</form>\r\n"
				+ "Result is:"+ result
				+ "</body>\r\n"
				+ "</html>");
		
		//response.getWriter().append("Result is : "+result);
	}


}
