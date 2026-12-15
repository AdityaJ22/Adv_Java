package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;



@WebFilter("/test")
public class FirstFilter implements Filter {
       
    static {
    	System.out.println("FirstFilter.static block");
    }
    public FirstFilter() {
        System.out.println("FirstFilter.TestFilter()");
    }
    
	public void init(FilterConfig fConfig) throws ServletException {
		System.out.println("FirstFilter.init()");
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		response.setContentType("text/html");
		
		PrintWriter printWriter = response.getWriter();
		printWriter.print("<h3>FirstFilter Started</h3>");
		
		System.out.println("FirstFilter.doFilter()"+ request.getRemoteAddr());
		
		
		chain.doFilter(request, response);
		printWriter.print("<h3>FirstFilter Ended</h3>");
	}

	
	public void destroy() {
		System.out.println("FirstFilter.destroy()");
	}

}
