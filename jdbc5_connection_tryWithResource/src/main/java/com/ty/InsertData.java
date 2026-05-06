package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {
	public static void main(String[] args) throws ClassNotFoundException {
		Class.forName("org.postgresql.Driver");

		// try with resource
		try (Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/jdbcconnection?user=postgres&password=root")) {
			Statement statement = connection.createStatement();

			String query = "insert into employee values(101, 'Smith',20000)";
			boolean res = statement.execute(query);

			System.out.println("Inserted Data..." + res);

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
