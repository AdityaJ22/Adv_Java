package com.project;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.project.dao.ProjectDaoHelper;


@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("RegisterServlet.doPost()");
		
		String id=request.getParameter("id");
		String name=request.getParameter("name");
		String userName=request.getParameter("username");
		String password=request.getParameter("password");
		String mobileNo=request.getParameter("mobileno");
		
		if(name.equalsIgnoreCase("")||userName.equalsIgnoreCase("")||password.equalsIgnoreCase("")||
				mobileNo.equalsIgnoreCase(""))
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
				String query="insert into teacherinfo values(?,?,?,?,?);";
				PreparedStatement pr = connection.prepareStatement(query);
				
				
				pr.setInt(1, Integer.parseInt(id));
				pr.setString(2, name);
				pr.setString(3, userName);
				pr.setString(4, password);
				pr.setInt(5, Integer.parseInt(mobileNo));
				
				int row=pr.executeUpdate();
				
				
				System.out.println(row+" Added Successfully");
				
				RequestDispatcher dispatcher = request.getRequestDispatcher("Login.jsp");
				dispatcher.forward(request, response);
				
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
