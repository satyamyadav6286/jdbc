package com.ty;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteData {
	public static void main(String[] args) throws SQLException {
		Connection connection = ConnectionPool.getConnection();

		Statement statement = connection.createStatement();
		boolean res = statement.execute("delete from student where id=101");
		ConnectionPool.receiveConnection(connection);

		System.out.println("Successfully data deleted: " + res);
	}
}
