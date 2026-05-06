package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class ConnectionPool {
	private static String driverPath = "org.postgresql.Driver";
	private static String url = "jdbc:postgresql://localhost:5432/connectionpool?user=postgres&password=root";
	private static String user = "postgres";
	private static String password = "root";
	private static ArrayList<Connection> connections = new ArrayList<Connection>();
	private static int POOL_Size = 5;

	static {
		try {
			Class.forName(driverPath);

			for (int i = 0; i < POOL_Size; i++) {
				connections.add(createConnection());
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private static Connection createConnection() {
		Connection connection = null;

		try {
			connection = DriverManager.getConnection(url, user, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return connection;
	}

	public static Connection getConnection() {
		if (!connections.isEmpty()) {
			return connections.remove(0);
		} else {
			return createConnection();
		}
	}

	public static void receiveConnection(Connection connection) {
		if (connections.size() < POOL_Size) {
			connections.add(connection);
		} else {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
