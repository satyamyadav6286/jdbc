package com.ty;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class UpdateData {
	public static void main(String[] args) throws IOException, SQLException {
		// load and register the driver
		File f = new File("db.properties");
		FileInputStream fileInputStream = new FileInputStream(f);
		Properties p = new Properties();
		p.load(fileInputStream);

		// create the connection
		Connection connection = DriverManager.getConnection(p.getProperty("url"), p);

		// create the statement
		CallableStatement callableStatement = connection.prepareCall("call updatedata(?,?)");
		callableStatement.setDouble(1, 90000);
		callableStatement.setInt(2, 101);

		// execute the statement or query
		int res = callableStatement.executeUpdate();

		// close the connection
		connection.close();

		System.out.println("Successfully data updated and no. of rows affected: " + res);
	}
}
