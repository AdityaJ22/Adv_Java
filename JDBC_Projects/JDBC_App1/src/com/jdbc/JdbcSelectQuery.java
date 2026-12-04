package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class JdbcSelectQuery {

	//CRUD
	public static void main(String[] args) {
		
		
		try {
			//step1:load & register driver
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
			//step2:get connection
			String url="jdbc:mysql://localhost:3306/jdbcapp";
			String username="root";
			String password="root";
			
			Connection con=DriverManager.getConnection(url, username, password);
			
			//Step3:create statement object
			Statement st = con.createStatement();
			
			//step4:send & execute query
			String query="select * from studentinformation";
			
			ResultSet resultSet=st.executeQuery(query);
			
			//step5:process the resultset
			
			while(resultSet.next())
			{
				System.out.println(resultSet.getInt("sid")+" "+resultSet.getString("sname")+" "+
						resultSet.getString("saddress")+" "+resultSet.getFloat("smarks"));
			}
			
			//setp6:close connection
			con.close();
			
			
		} catch (SQLException e) {
			System.out.println("Error In SQL Driver: "+e.getMessage());
		}
		catch (Exception e) {
			System.out.println("Error In JDBC: "+e.getMessage());
		}
		
		
	}

}
