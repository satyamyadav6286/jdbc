package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteData {
	public static void main(String[] args) {
		try {
			//load and register the driver
			Class.forName("org.postgresql.Driver");
			
			//create the connection
			String url = "jdbc:postgresql://localhost:5432/firstJDBC";
			String user = "postgres";
			String password = "root";
			Connection connection = DriverManager.getConnection(url,user,password);
			
			//create the statement
			Statement statement = connection.createStatement();
			
			//execute the statement
			boolean res = statement.execute("delete from employee where id=101");
			
			//close the connection
			connection.close();
			
			System.out.println("Successfully data deleted: " + res);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
