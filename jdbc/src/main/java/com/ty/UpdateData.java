package com.ty;

import org.postgresql.Driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateData {
	public static void main(String[] args) throws SQLException {
		//load and register the driver
		Driver d = new Driver();
		DriverManager.registerDriver(d);

		//create the connection
		Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/firstJDBC","postgres","root");
		
		//create the statement
		Statement statement= connection.createStatement();
		
		//execute the statement/query
		statement.execute("update employee set salary=100000 where id=101");
		
		//close the connection
		connection.close();
		
		System.out.println("Data Updated Successfully...");
	}
}
