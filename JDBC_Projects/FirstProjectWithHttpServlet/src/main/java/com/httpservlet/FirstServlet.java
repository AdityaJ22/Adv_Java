package com.httpservlet;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/test")
public class FirstServlet extends HttpServlet {
	
	
	
	
	
	@Override
	public void init() throws ServletException {
		ServletContext context=getServletContext();
		context.setAttribute("name","test");
		context.setAttribute("address","demo");
		
	}

	
	
	
	
	
	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse resp) throws javax.servlet.ServletException, java.io.IOException
	{
			System.out.println("FirstServlet.doGet()");
			
			
	}
	
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws javax.servlet.ServletException, java.io.IOException
	{
		String name=req.getParameter("field1");
		System.out.println("FirstServlet.doPost()-"+name);
	}
       
    

}
