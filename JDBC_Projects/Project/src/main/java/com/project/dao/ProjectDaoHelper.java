package com.project.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class ProjectDaoHelper {
	
	public static Connection getDBConnection()
	{
		Connection con=null;
		try {

			//step2:get connection
			String jdbcUrl="jdbc:mysql://localhost:3306/jdbcapp";
			String url="jdbc:mysql://localhost:3306/jdbcapp";
			String username="root";
			String password="root";
			
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
			con=DriverManager.getConnection(url, username, password);
			
		} catch (SQLException e) {
			System.out.println("Error In SQL Driver: "+e.getMessage());
		}
		catch (Exception e) {
			System.out.println("Error In JDBC: "+e.getMessage());
		}
		
		return con;
	}

}
