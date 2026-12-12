package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class UserInfo
 */
@WebServlet("/userinfo")
public class UserInfo extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		HttpSession httpSession = request.getSession();
		
		Object name=httpSession.getAttribute("name");
		Object address=httpSession.getAttribute("address");
		Object age=httpSession.getAttribute("age");
		Object mobile=httpSession.getAttribute("mobile");
		
		PrintWriter pw = response.getWriter();
		pw.print("<center>");
		pw.print("<h3>Name:"+name+"</h3>");
		pw.print("<h3>Address:"+address+"</h3>");
		pw.print("<h3>Age:"+age+"</h3>");
		pw.print("<h3>Mobile No:"+mobile+"</h3>");
		
		pw.close();
	}

	

}
