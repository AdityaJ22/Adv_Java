package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class DataServlet
 */
@WebServlet("/data")
public class DataServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		
		Cookie[] cookies = request.getCookies();
		
		String name=cookies[0].getValue();
		String age = cookies[1].getValue();
		
		PrintWriter pw = response.getWriter();
		pw.print("<center>");
		pw.print("<h3>Name:"+name+"</h3>");
	
		pw.print("<h3>Age:"+age+"</h3>");
	
		
		pw.close();
	}

}
