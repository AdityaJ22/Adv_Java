package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/form")
public class Form2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		String age = request.getParameter("age");
		String mobile = request.getParameter("mobile");
		
		HttpSession session = request.getSession();
		session.setAttribute("age", age);
		session.setAttribute("mobile", mobile);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/userinfo");
		dispatcher.forward(request, response);
		
		
	}

}
