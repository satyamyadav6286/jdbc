package com.ty;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.postgresql.Driver;

public class InsertData {
	public static void main(String[] args) throws SQLException {
		// load and register the driver
		Driver d = new Driver();
		DriverManager.registerDriver(d);

		// create the connection
		Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/callableStatement?user=postgres&password=root");

		// create a statement
		CallableStatement callableStatement = connection.prepareCall("call insertdata(?,?,?)");
		callableStatement.setInt(1, 101);
		callableStatement.setString(2, "Ramu");
		callableStatement.setDouble(3, 45000);

		// execute the statement
		int res = callableStatement.executeUpdate();

		// close the connection
		connection.close();

		System.out.println("Data Inserted Successfully: " + res);

	}
}
