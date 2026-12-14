package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UserInfo2
 */
@WebServlet("/userinfo2")
public class UserInfo2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//response.setContentType("text/html");
		
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		
		String email = request.getParameter("email");
		String mob = request.getParameter("mob");
		
		PrintWriter pw = response.getWriter();
		pw.print("<body bgcolor='cyan'>");
		pw.print("<center>");
		pw.print("<h3>User Info</h3>");
		pw.print("<input type='text' name='name' value='"+name+"' /><br><br>");
		pw.print("<input type='text' name='address' value='"+address+"' /><br><br>");
	
		pw.print("<input type='text' name='email' value='"+email+"' /><br><br>");
		pw.print("<input type='text' name='mob' value='"+mob+"' /><br><br>");
		pw.print("<input type='submit' value='Next'/>");
	
		pw.print("</center>");
		pw.print("</body>");
	}

}
