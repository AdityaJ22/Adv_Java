package com.servlet;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = {"/test"},loadOnStartup = 1)
public class FirstServlet extends GenericServlet{
	
	static {
		System.out.println("FirstServlet.static");
	}
	
	public FirstServlet() {
		System.out.println("FirstServlet.FirstServlet()");
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("FirstServlet.service()");
		
		
	}
	
	

}
