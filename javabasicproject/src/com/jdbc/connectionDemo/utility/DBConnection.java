
package com.jdbc.connectionDemo.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	public static Connection getConnection() {

		Connection con = null;

		try {

			// Step 1: Loading the driver

			Class.forName("com.mysql.cj.jdbc.Driver");

			// Step 2: Establishing the connection

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC_DB", "root", "Anupati@2003");

		} catch (Exception e) {

			System.out.println(e);

		}

		return con;
	}

}
