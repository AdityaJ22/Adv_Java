package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class JdbcHikariCP {

	public static void main(String[] args) throws SQLException {

		
		Connection connection=HikariCPHelper.getDBConnection();
		
		String query="select * from studentinformation;";
		
		
		PreparedStatement preparedStatement = connection.prepareStatement(query);
		
		ResultSet resultSet=preparedStatement.executeQuery();
		
		while(resultSet.next())
		{
			System.out.println(resultSet.getInt("sid")+" "+resultSet.getString("sname")+" "+
					resultSet.getString("saddress")+" "+resultSet.getFloat("smarks"));
		}
		
		//setp6:close connection
		connection.close();
		
		
	}

}
