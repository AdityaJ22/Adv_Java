package com.servelt;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FirstServlet
 */
@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("deprecation")
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		
		PrintWriter pw = response.getWriter();
		pw.print("<body bgcolor='pink'>");
		pw.print("<center>");
		pw.print("<form action='"+response.encodeUrl("./userinfo2")+"' method='GET'>");
		pw.print("<h3>User Info</h3>");
		pw.print("<input type='text' name='email' placeholder='Enter a email' /><br><br>");
		pw.print("<input type='text' name='mob' placeholder='Enter a Mob No' /><br><br>");
		pw.print("<input type='submit' value='Next'/>");
		pw.print("</form>");
		pw.print("</center>");
		pw.print("</body>");
	}

}
