package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AgeValidatorServlet
 */
@WebServlet("/age")
public class AgeValidatorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String sAge = request.getParameter("age");
		int age = Integer.parseInt(sAge);
		
		if(age<18) {
			//response.sendError(401,"Your Not Eligible For Voting");
			response.sendRedirect("https://www.eci.gov.in/election-laws");
		}
			
		else
		{
			response.setContentType("text/html");
			PrintWriter pw = response.getWriter();
			pw.print("<center><h2>Your Eligible For Voting</h2><br>");
			pw.print("<a href='https://www.eci.gov.in'>Register For Voting</a></center>");
			pw.close();
		}
			
	}

}
