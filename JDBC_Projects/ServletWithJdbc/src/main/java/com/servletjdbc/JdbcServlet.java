package com.servletjdbc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mysql.cj.jdbc.Driver;

/**
 * Servlet implementation class JdbcServlet
 */
@WebServlet(
		urlPatterns = { "/jdbc" }, 
		initParams = { 
				@WebInitParam(name = "jdbc_url", value = "jdbc:mysql://localhost:3306/jdbcapp"), 
				@WebInitParam(name = "jdbc_driver", value = "com.mysql.cj.jdbc.Driver"), 
				@WebInitParam(name = "jdbc_username", value = "root"), 
				@WebInitParam(name = "jdbc_password", value = "root")
		})
public class JdbcServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	Connection connection = null;
       
 
	public void init() throws ServletException {
		ServletConfig config = getServletConfig();
		
		String jdbcUrl = config.getInitParameter("jdbc_url");
		String jdbcPassword = config.getInitParameter("jdbc_password");
		String jdbcUserName= config.getInitParameter("jdbc_username");
		String jdbcDriver= config.getInitParameter("jdbc_driver");
		
		try
		{
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			connection=DriverManager.getConnection(jdbcUrl, jdbcUserName, jdbcPassword);
			
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		String sName = request.getParameter("sname");
		String sAddress = request.getParameter("saddress");
		String sMarks = request.getParameter("smarks");
		Float fMarks=Float.valueOf(sMarks);
		
		response.setContentType("text/html");
		
		
		try
		{
			//Step3:create statement object\
			String query="insert into studentinformation(`sid`,`sname`,`saddress`,`smarks`)values(?,?,?,?);";
			PreparedStatement pr = connection.prepareStatement(query);
			
			
			pr.setInt(1, 7);
			pr.setString(2,sName );
			pr.setString(3, sAddress);
			pr.setFloat(4, fMarks);
			
			int row=pr.executeUpdate();
			
			//step5:process the resultset
			System.out.println(row+" Added Successfully");
			PrintWriter pw = response.getWriter();
			pw.print("<center> Student Record Added Successfully </center>");
			pw.close();
			connection.close();
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
