package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteData {
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		// load and register the driver
		Class.forName("org.postgresql.Driver");

		// create connection
		Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/database2?user=postgres&password=root");

		// create statement
		PreparedStatement preparedStatement = connection.prepareStatement("delete from student where sid=?");
		preparedStatement.setInt(1, 103);

		// execute statement/query
		boolean res = preparedStatement.execute();

		// close the connection
		connection.close();

		System.out.println("Data Deleted Successfully: " + res);

	}
}
