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
import javax.servlet.http.HttpFilter;

/**
 * Servlet Filter implementation class SecondFilter
 */
@WebFilter("/test")
public class SecondFilter implements Filter {
       
	 static {
	    	System.out.println("SecondFilter.static block");
	    }
	    public SecondFilter() {
	        System.out.println("SecondFilter.TestFilter()");
	    }
	    
		public void init(FilterConfig fConfig) throws ServletException {
			System.out.println("SecondFilter.init()");
		}

		public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
			response.setContentType("text/html");
			
			PrintWriter printWriter = response.getWriter();
			printWriter.print("<h3>SecondFilter Started</h3>");
			
			System.out.println("SecondFilter.doFilter()"+ request.getRemoteAddr());
			
			
			chain.doFilter(request, response);
			printWriter.print("<h3>SecondFilter Ended</h3>");
		}

		
		public void destroy() {
			System.out.println("SecondFilter.destroy()");
		}


}
