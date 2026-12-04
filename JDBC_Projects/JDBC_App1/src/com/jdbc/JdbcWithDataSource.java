package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import com.mysql.cj.jdbc.MysqlDataSource;

public class JdbcWithDataSource {

	public static void main(String[] args) throws SQLException {

		String url="jdbc:mysql://localhost:3306/jdbcapp";
		String username="root";
		String password="root";
		
		MysqlDataSource ds = new MysqlDataSource();
		
		ds.setUser(username);
		ds.setPassword(password);
		ds.setUrl(url);
		
		Connection connection=ds.getConnection();
		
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
