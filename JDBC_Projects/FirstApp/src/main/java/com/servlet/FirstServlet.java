package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class FirstServlet implements Servlet {
	
	static {
		System.out.println("FirstServlet.Static Block");
	}
	
	public FirstServlet() {
		System.out.println("FirstServlet.FirstServlet()");
	}

	@Override
	public void destroy() {
		System.out.println("FirstServlet.destroy()");
		
	}

	@Override
	public ServletConfig getServletConfig() {
		System.out.println("FirstServlet.getServletConfig()");
		return null;
	}

	@Override
	public String getServletInfo() {
		System.out.println("FirstServlet.getServletInfo()");
		return null;
	}

	@Override
	public void init(ServletConfig config) throws ServletException {

		System.out.println("FirstServlet.init()");
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("FirstServlet.service()");
		
		res.setContentType("text/html");
		
		PrintWriter pw = res.getWriter();
		
		pw.print("<h1>Hi User</h1>");
		
		pw.close();
		
		
		
	}
	
	

}
