package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcCaallableStatement {

	public static void main(String[] args) throws SQLException {
		
		String proc="{call getStudent(?)}";

		
		Connection connection=HikariCPHelper.getDBConnection();
		
		CallableStatement callableStatement = connection.prepareCall(proc);
		callableStatement.setInt(1, 1);
		
		callableStatement.execute();
		
		ResultSet resultSet=callableStatement.getResultSet();
		
		while(resultSet.next())
		{
			System.out.println(resultSet.getInt("sid")+" "+resultSet.getString("sname")+" "+
					resultSet.getString("saddress")+" "+resultSet.getFloat("smarks"));
		}
		
		//setp6:close connection
		connection.close();
	}

}
