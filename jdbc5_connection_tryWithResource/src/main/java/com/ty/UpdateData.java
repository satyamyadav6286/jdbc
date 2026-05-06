package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateData {
	public static void main(String[] args) throws ClassNotFoundException {
		Class.forName("org.postgresql.Driver");

		try (Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/jdbcconnection?user=postgres&password=root")) {
			Statement statement = connection.createStatement();

			String query = "update employee set esal=50000 where eid=101";
			boolean res = statement.execute(query);

			System.out.println("Data updated successfully..." + res);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
