package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class TestServlet
 */
@WebServlet("/test")
public class TestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    static {
    	System.out.println("TestServlet.static  block");
    }
	
    public TestServlet() {
        System.out.println("TestServlet.TestServlet()");
    }
    

	@Override
	public void init() throws ServletException {
		System.out.println("TestServlet.init()");
	}
	
	

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		PrintWriter printWriter = response.getWriter();
		
		printWriter.print("<h3>In Servlet</h3>");
		
	}
	
	@Override
	public void destroy() {
		System.out.println("TestServlet.destroy()");
		
	}

}
