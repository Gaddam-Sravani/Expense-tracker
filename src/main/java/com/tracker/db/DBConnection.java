package com.tracker.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String URL="jdbc:mysql://localhost:3306/expense_tracker";
	private static final String user="tracker_user";
	private static final String password="tracker123";
	public static void main(String...args) {
		try(Connection con=DBConnection.getConnection()) {
			System.out.println("Connected Successfully!!");
		}
		catch(SQLException se) {
			se.printStackTrace();
		}	
	}
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL,user,password);
	}
}

