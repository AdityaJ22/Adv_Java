package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class UserData
 */
@WebServlet("/user")
public class UserData extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		
		HttpSession session = request.getSession();
		session.setAttribute("name", name);
		session.setAttribute("address",address);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/form2.html");
		dispatcher.forward(request, response);
		
	}

}
