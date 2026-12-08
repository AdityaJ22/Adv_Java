package com.httpservlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SecondServlet
 */
@WebServlet("/test2")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	String name=null;
	List<Object>nameList = new ArrayList<>();
	
	@Override
	public void init() throws ServletException {
		ServletContext context = getServletContext();
		 name=(String) context.getAttribute("name");
		
		System.out.println("SecondServlet.doGet()-"+name);
		
		Enumeration<String> names=context.getAttributeNames();
		
		while(names.hasMoreElements())
		{
			String key = names.nextElement();
			Object val =  context.getAttribute(key);
			nameList.add(val);			
			
		}
	}
   
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
		System.out.println("SecondServlet.doGet()-"+name);
		
	System.out.println(nameList);
		
	}

	

}
