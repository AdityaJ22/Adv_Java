package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcInserUserInput {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Student ID");
		int sId = sc.nextInt();
		
		System.out.println("Enter a Student Name");
		String sName = sc.next();
		
		System.out.println("Enter a Student Address");
		String sAddress = sc.next();
		
		System.out.println("Enter a Student Marks");
		float sMarks = sc.nextFloat();
		
		try {

			//step2:get connection
			String url="jdbc:mysql://localhost:3306/jdbcapp";
			String username="root";
			String password="root";
			
			Connection con=DriverManager.getConnection(url, username, password);
			
			//Step3:create statement object
			Statement st = con.createStatement();
			
			//step4:send & execute query
			String query="insert into studentinformation values("+sId+",'"+sName+"','"+sAddress+"','"+sMarks+"')";
			
			int row=st.executeUpdate(query);
			
			//step5:process the resultset
			if(row>0)
				System.out.println(row+" Added Successfully");
			else
				System.out.println("Something Went Wrong");
			
			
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
