package com.jspider.jdbc_preparedstatement_crud_operation.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class ProductConnection {
	
	public static Connection getProductConnection() {
		
		try {
			Driver driver=new Driver();
			DriverManager.registerDriver(driver);
			
		return	DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc-a7", "root", "Shivi@0424");
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
			return null;
		}
	}

}
