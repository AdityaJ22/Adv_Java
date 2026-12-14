package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UserInfo1
 */
@WebServlet("/userinfo1")
public class UserInfo1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		
		
		PrintWriter pw = response.getWriter();
		pw.print("<body bgcolor='pink'>");
		pw.print("<center>");
		pw.print("<form action='./userinfo2' method='POST'>");
		pw.print("<input type='hidden' name='name' value='"+name+"' /><br>");
		pw.print("<input type='hidden' name='address' value='"+address+"' /><br>");
		pw.print("<h3>User Info</h3>");
		pw.print("<input type='text' name='email' placeholder='Enter a email' /><br><br>");
		pw.print("<input type='text' name='mob' placeholder='Enter a Mob No' /><br><br>");
		pw.print("<input type='submit' value='Next'/>");
		pw.print("</form>");
		pw.print("</center>");
		pw.print("</body>");
		
		
		
	}

}
