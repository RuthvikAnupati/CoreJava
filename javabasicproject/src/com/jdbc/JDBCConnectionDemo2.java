package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCConnectionDemo2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC_DB", "root", "Anupati@2003");

		String sqlQuery = "insert into jdbc_connection values(?,?,?)";

		PreparedStatement ps = con.prepareStatement(sqlQuery);
		ps.setInt(1, 3);
		ps.setString(2, "vinod");
		ps.setInt(3, 90);

		int n = ps.executeUpdate();
		if (n > 0) {
			System.out.println(n + " row(s) inserted");
		} else {
			System.out.println("Something Went Wrong!!!!");
		}

		ps.close();
		con.close();
	}

}
