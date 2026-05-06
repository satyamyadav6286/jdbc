package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertDataIntoTable {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//load and register the driver
		Class.forName("org.postgresql.Driver");
		
		//create the connection
		Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/firstJDBC","postgres","root");
		
		//create the statement
		Statement statement = connection.createStatement();
		
		//execute the statement/query
		statement.execute("insert into employee values(102,'Smith',60000)");
		
		//close the connection
		connection.close();
		
		System.out.println("Successfully data inserted to DB...");
	}
}
