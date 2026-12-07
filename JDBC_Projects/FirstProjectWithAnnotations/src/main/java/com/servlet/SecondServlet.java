package com.servlet;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = {"/second"},loadOnStartup = 1)
public class SecondServlet extends GenericServlet{

	
	static {
		System.out.println("SecondServlet.static");
	}
	
	public SecondServlet() {
		System.out.println("SecondServlet.SecondServlet()");
	}
	
	
	
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("SecondServlet.service()");
		
	}
	

}
