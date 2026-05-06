package com.ty;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {
	public static void main(String[] args) throws SQLException {
		Connection connection = ConnectionPool.getConnection();

		Statement statement = connection.createStatement();
		boolean res = statement.execute("insert into student values(102,'Rohan',23)");
		ConnectionPool.receiveConnection(connection);

		System.out.println("Successfully data inserted into DB: " + res);
	}
}