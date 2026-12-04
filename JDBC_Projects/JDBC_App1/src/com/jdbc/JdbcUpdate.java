package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * Drawback Of Statement-
 * 	1.everytime it compiles the same query.
 * 	2.SQL Injection -
 * 
 * PreparedStatement
 */

public class JdbcUpdate {

	public static void main(String[] args) throws SQLException {

		//step2:get connection
		String url="jdbc:mysql://localhost:3306/jdbcapp";
		String username="root";
		String password="root";
		
		Connection con=DriverManager.getConnection(url, username, password);
		
		//Step3:create statement object
		Statement st = con.createStatement();
		
		//step4:send & execute query
		String selectQuery="select * from studentinformation where sid=6";
		
		ResultSet resultSet=st.executeQuery(selectQuery);
		
		if(resultSet.next())
		{
			
			String updateQuery = "update studentinformation SET sname='Test2' where sid=1";
			int row=st.executeUpdate(updateQuery);
			
			if(row>0)
				System.out.println(row+" updated successfully");
			else
				System.out.println("Something went wrong");
		}
		else
			System.out.println("Data is not present");
		
		con.close();
		
		
		
	}

}
