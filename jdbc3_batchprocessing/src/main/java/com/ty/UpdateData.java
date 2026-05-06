package com.ty;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Properties;

public class UpdateData {
	public static void main(String[] args) throws IOException, ClassNotFoundException, SQLException {
		FileInputStream f = new FileInputStream("db.properties");
		Properties p = new Properties();
		p.load(f);
		String driveraddress = p.getProperty("driverclasspath");

		// load and register the driver
		Class.forName(driveraddress);

		// create the connection
//	Connection connection = DriverManager.getConnection(p.getProperty("url"), p.getProperty("user"),
//			p.getProperty("password"));
		Connection connection = DriverManager.getConnection(p.getProperty("url"), p);

		// create the statement
		PreparedStatement preparedStatement = connection.prepareStatement("update product set price=? where pid=?");
		preparedStatement.setDouble(1, 900);
		preparedStatement.setInt(2, 101);
//	preparedStatement.setString(2, "Bottle");
		preparedStatement.addBatch();
		/*******************************************/
		preparedStatement.setDouble(1, 75000);
		preparedStatement.setInt(2, 102);
//	preparedStatement.setString(2, "Laptop");
		preparedStatement.addBatch();
		/*******************************************/
		preparedStatement.setDouble(1, 85000);
		preparedStatement.setInt(2, 103);
//	preparedStatement.setString(2, "Phone");
		preparedStatement.addBatch();
		/*******************************************/
		preparedStatement.setDouble(1, 100000);
		preparedStatement.setInt(2, 104);
//	preparedStatement.setString(2, "IPad");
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
