package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FetchDataFromDB {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// load and register the driver
		Class.forName("org.postgresql.Driver");

		// create connection
		Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/database2?user=postgres&password=root");

		// create statement
		PreparedStatement preparedStatement = connection.prepareStatement("select * from student order by sid ASC");

		// execute statement/query
		ResultSet res = preparedStatement.executeQuery();
		while (res.next()) {
			System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getInt(3));
		}

		// close the connection
		connection.close();

		System.out.println("Data Fetched Successfully");
	}
}