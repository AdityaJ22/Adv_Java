package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class JdbcSelectPreparedStatement {

	public static void main(String[] args) {
		try {

			//step2:get connection
			String url="jdbc:mysql://localhost:3306/jdbcapp";
			String username="root";
			String password="root";
			
			Connection con=DriverManager.getConnection(url, username, password);
			
			String query="select * from studentinformation;";
			
			//Step3:create statement object
			PreparedStatement st = con.prepareStatement(query);
			
			//step4:send & execute query
			ResultSet resultSet=st.executeQuery();
			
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
