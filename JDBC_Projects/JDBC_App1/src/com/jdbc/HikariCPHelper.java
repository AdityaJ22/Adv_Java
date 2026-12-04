package com.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class HikariCPHelper {
	
	public static Connection getDBConnection() throws SQLException
	{
		String url="jdbc:mysql://localhost:3306/jdbcapp";
		String username="root";
		String password="root";
		
		//configuration
		HikariConfig cp = new HikariConfig();
		cp.setJdbcUrl(url);
		cp.setUsername(username);
		cp.setPassword(password);
		
		//connection Pool Config
		
		cp.setMaximumPoolSize(5);
		cp.setMinimumIdle(2);
		cp.setConnectionTimeout(3000);
		
		//create connection pool
		HikariDataSource ds = new HikariDataSource(cp);
		
		Connection connection=ds.getConnection();
		
		return connection;
	}

}
