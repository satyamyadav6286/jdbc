package com.ty;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchData {
	public static void main(String[] args) throws SQLException {
		Connection connection = ConnectionPool.getConnection();

		Statement statement = connection.createStatement();
		ResultSet rs = statement.executeQuery("select * from student");
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " id");
			System.out.println(rs.getString(2) + " name");
			System.out.println(rs.getInt(3) + " sal");

			System.out.println("===================================");
		}
		ConnectionPool.receiveConnection(connection);

		System.out.println("Successfully data deleted fetched...");
	}
}
