package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/first")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		pw.print("<h2>First Servlet</h2>");
		
		request.setAttribute("name","Test");
		
		RequestDispatcher rd = request.getRequestDispatcher("/second");
		rd.forward(request, response);
		System.out.println("FirstServlet.doGet()");
		pw.print("<h2>First Servlet</h2>");
		pw.close();
		
		
	}

}
