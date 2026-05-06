package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import org.postgresql.Driver;

public class CreateTable {
	public static void main(String[] args) {
		Driver d = new Driver();
		try {
			DriverManager.registerDriver(d);

			Connection connection = DriverManager
					.getConnection("jdbc:postgresql://localhost:5432/jdbcconnection?user=postgres&password=root");

			Statement statement = connection.createStatement();

			String query = "create table employee(eid INT PRIMARY KEY, ename VARCHAR(45), esal DOUBLE PRECISION)";

			boolean res = statement.execute(query);

			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Successfully table created...");
	}
}
