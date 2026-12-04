package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class JdbcInsertPreparedStatement {

	public static void main(String[] args) {
		try {

			//step2:get connection
			String url="jdbc:mysql://localhost:3306/jdbcapp";
			String username="root";
			String password="root";
			
			Connection con=DriverManager.getConnection(url, username, password);
			
			//Step3:create statement object\
			String query="insert into studentinformation(`sid`,`sname`,`saddress`,`smarks`)values(?,?,?,?);";
			PreparedStatement pr = con.prepareStatement(query);
			
			
			pr.setInt(1, 6);
			pr.setString(2, "Demo");
			pr.setString(3, "Demo Address");
			pr.setFloat(4, 92.3f);
			
			int row=pr.executeUpdate();
			
			//step5:process the resultset
			System.out.println(row+" Added Successfully");
			
			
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
