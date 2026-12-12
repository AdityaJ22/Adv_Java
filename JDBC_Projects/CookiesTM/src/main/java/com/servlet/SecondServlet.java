package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SecondServlet
 */
@WebServlet("/second")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		String age = request.getParameter("age");
		String mobile = request.getParameter("mobile");
		
		Cookie c2 = new Cookie("age",age);
		
		response.addCookie(c2);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/data");
		dispatcher.forward(request, response);
		
	}

}
