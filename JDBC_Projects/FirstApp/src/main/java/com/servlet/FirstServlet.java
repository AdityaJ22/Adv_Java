package com.servlet;

import java.io.IOException;

import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class FirstServlet implements Servlet {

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
		
	}
	
	

}
