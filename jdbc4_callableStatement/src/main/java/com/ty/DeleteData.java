package com.ty;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;

public class DeleteData {
	public static void main(String[] args) throws SQLException {

		// Register driver
		Driver d = new Driver();
		DriverManager.registerDriver(d);

		// Establish connection
		Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/callableStatement?user=postgres&password=root");

		// Call delete procedure
		CallableStatement callableStatement = connection.prepareCall("call deletedata(?)");

		// Set parameter (id to delete)
		callableStatement.setInt(1, 101);

		// Execute
		int res = callableStatement.executeUpdate();

		// Close connection
		connection.close();

		System.out.println("Data deleted successfully: " + res);
	}
}