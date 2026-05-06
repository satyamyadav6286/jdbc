package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertData {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// load and register the driver
		Class.forName("org.postgresql.Driver");

		// create connection
		Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/database2?user=postgres&password=root");

		// create statement
		PreparedStatement preparedStatement = connection.prepareStatement("insert into student values(?,?,?)");
		preparedStatement.setInt(1, 103);
		preparedStatement.setString(2, "Satyam");
		preparedStatement.setInt(3, 22);

		// execute statement/query
		boolean res = preparedStatement.execute();

		// close the connection
		connection.close();

		System.out.println("Data Inserted Successfully: " + res);
	}
}
