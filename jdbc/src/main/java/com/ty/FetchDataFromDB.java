package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchDataFromDB {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// load and register the driver
		Class.forName("org.postgresql.Driver");

		// create connection
		Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/firstJDBC?user=postgres&password=root");

		// create statement
		Statement statement = connection.createStatement();

		// execute statement/query
		ResultSet rs = statement.executeQuery("select * from employee");
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " id");
			System.out.println(rs.getString(2) + " name");
			System.out.println(rs.getDouble(3) + " salary");
			
			System.out.println("===================================");
		}

		// close the connection
		connection.close();

		System.out.println("Successfully data displayed in java");
	}
}
