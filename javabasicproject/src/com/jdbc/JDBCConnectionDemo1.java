package com.jdbc;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnectionDemo1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		// Step - 1 : Loading The Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Step - 2 : Establish The Connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC_DB", "root", "Anupati@2003");

		// Step - 3 : Statements
		Statement st = con.createStatement();
		int n = st.executeUpdate("insert into jdbc_connection values(2,'bhoo',100)");
		if (n > 0) {
			System.out.println(n + " row's inserted");
		} else {
			System.out.println("Something Went Wrong!!!");
		}
	}

}
