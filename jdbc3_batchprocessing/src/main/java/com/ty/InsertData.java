package com.ty;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Properties;

public class InsertData {
	public static void main(String[] args) throws IOException, ClassNotFoundException, SQLException {
		FileInputStream f = new FileInputStream("db.properties");
		Properties p = new Properties();
		p.load(f);
		String driveraddress = p.getProperty("driverclasspath");

		// load and register the driver
		Class.forName(driveraddress);

		// create the connection
//		Connection connection = DriverManager.getConnection(p.getProperty("url"), p.getProperty("user"),
//				p.getProperty("password"));
		Connection connection = DriverManager.getConnection(p.getProperty("url"), p);

		// create the statement
		PreparedStatement preparedStatement = connection.prepareStatement("insert into product values(?,?,?)");
		preparedStatement.setInt(1, 101);
		preparedStatement.setString(2, "Bottle");
		preparedStatement.setDouble(3, 700);
		preparedStatement.addBatch();
		/*******************************************/
		preparedStatement.setInt(1, 102);
		preparedStatement.setString(2, "Laptop");
		preparedStatement.setDouble(3, 70000);
		preparedStatement.addBatch();
		/*******************************************/
		preparedStatement.setInt(1, 103);
		preparedStatement.setString(2, "Phone");
		preparedStatement.setDouble(3, 80000);
		preparedStatement.addBatch();
		/*******************************************/
		preparedStatement.setInt(1, 104);
		preparedStatement.setString(2, "IPad");
		preparedStatement.setDouble(3, 90000);
		preparedStatement.addBatch();
		/*******************************************/

		// execute the statement/query
		int[] arr = preparedStatement.executeBatch();

		// close the connection
		connection.close();
		System.out.println("Successfully executed batch...");
		System.out.println(Arrays.toString(arr));
	}
}
