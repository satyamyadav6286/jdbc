package com.ty;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class FetchData {
	public static void main(String[] args) throws ClassNotFoundException, IOException, SQLException {
		FileInputStream f = new FileInputStream("db.properties");
		Properties p = new Properties();
		p.load(f);
		String driveraddress = p.getProperty("driverclasspath");

		// load and register the driver
		Class.forName(driveraddress);

		// create the connection
		Connection connection = DriverManager.getConnection(p.getProperty("url"), p);

		// create the statement
		PreparedStatement preparedStatement = connection.prepareStatement("select * from product order by pid ASC");

		// execute the statement/query
		ResultSet rs = preparedStatement.executeQuery();

		// print data
		while (rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3));
		}

		// close the connection
		connection.close();

		System.out.println("Data Fetched Successfully");
	}
}