package com.ty;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Properties;

public class DeleteData {
	public static void main(String[] args) throws IOException, SQLException, ClassNotFoundException {
		FileInputStream f = new FileInputStream("db.properties");
		Properties p = new Properties();
		p.load(f);
		String driveraddress = p.getProperty("driverclasspath");

		// load and register the driver
		Class.forName(driveraddress);

		// create the connection
//Connection connection = DriverManager.getConnection(p.getProperty("url"), p.getProperty("user"),
//		p.getProperty("password"));
		Connection connection = DriverManager.getConnection(p.getProperty("url"), p);

		// create the statement
		PreparedStatement preparedStatement = connection.prepareStatement("delete from product where pid=?");
		preparedStatement.setInt(1, 103);
		preparedStatement.addBatch();
		/*******************************************/
		preparedStatement.setInt(1, 104);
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
