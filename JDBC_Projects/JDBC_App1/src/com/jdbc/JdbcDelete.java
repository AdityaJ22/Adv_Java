package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcDelete {

	public static void main(String[] args) {
		
		try {

			//step2:get connection
			String url="jdbc:mysql://localhost:3306/jdbcapp";
			String username="root";
			String password="root";
			
			Connection con=DriverManager.getConnection(url, username, password);
			
			//Step3:create statement object
			Statement st = con.createStatement();
			
			//step4:send & execute query
			String query="delete from studentinformation where sid=6;";
			
			int row=st.executeUpdate(query);
			
			//step5:process the resultset
			if(row>0)
				System.out.println(row+" Deleted Successfully");
			else
				System.out.println("Something went wrong");
			
			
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
