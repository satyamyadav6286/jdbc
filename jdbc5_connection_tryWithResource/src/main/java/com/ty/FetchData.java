package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchData {
	public static void main(String[] args) throws ClassNotFoundException {
		Class.forName("org.postgresql.Driver");

		try (Connection connection = DriverManager
				.getConnection("jdbc:postgresql://localhost:5432/jdbcconnection?user=postgres&password=root")) {
			Statement statement = connection.createStatement();

			String query = "select * from employee";
			ResultSet rs = statement.executeQuery(query);
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " eid");
				System.out.println(rs.getString(2) + " ename");
				System.out.println(rs.getDouble(3) + " esal");

				System.out.println("===================================");
			}

			System.out.println("Data Fetched successfully...");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
