package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/dao_implement_aug_sep";
	private static final String USERNAME ="root";
	private static final String PASSWORD ="Brahmi@123#";
	private static Connection connection;
  
	public static Connection getConnection(){
		//1.load the driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//2.establish connection
			connection=DriverManager.getConnection(URL,USERNAME ,PASSWORD);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		catch (SQLException e) {
			e.printStackTrace();
		}
		return connection;
		
		
	}
}
