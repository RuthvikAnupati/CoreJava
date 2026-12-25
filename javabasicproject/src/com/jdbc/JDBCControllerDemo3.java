package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JDBCControllerDemo3 {
	public void select() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC_DB", "root", "Anupati@2003");
			PreparedStatement ps = con.prepareStatement("select * from jdbc_connection");
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " : " +rs.getString(2) + " : " +rs.getInt(3));
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
