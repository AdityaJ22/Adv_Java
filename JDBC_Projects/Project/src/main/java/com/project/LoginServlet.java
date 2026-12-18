package com.project;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.project.dao.ProjectDaoHelper;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("LoginServlet.doPost()");
		
		String userName=request.getParameter("username");
		String password=request.getParameter("password");
		request.setAttribute("login", false);
		
		if(userName.equalsIgnoreCase("")||password.equalsIgnoreCase(""))
		{
				RequestDispatcher dispatcher = request.getRequestDispatcher("Error.jsp");
				dispatcher.forward(request, response);
		}
		
		else
		{
			try {
			Connection connection=ProjectDaoHelper.getDBConnection();
			
			if(connection!=null)
			{
				String query="select * from teacherinfo where `tusername`=? and  `tpassword`=?;";
				PreparedStatement pr = connection.prepareStatement(query);
				
				
				
				pr.setString(1, userName);
				pr.setString(2, password);
			
				
				ResultSet resultSet=pr.executeQuery();
				
				if(resultSet.next())
				{
					request.setAttribute("login", true);
					RequestDispatcher dispatcher = request.getRequestDispatcher("Home.jsp");
					dispatcher.forward(request, response);
				}
				else
				{
					RequestDispatcher dispatcher = request.getRequestDispatcher("Login.jsp");
					dispatcher.forward(request, response);
				}
				
				}
			connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}catch (Exception e) {
					e.printStackTrace();
				}
				
			}
	}

}
