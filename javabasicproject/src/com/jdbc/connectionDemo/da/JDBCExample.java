
package com.jdbc.connectionDemo.da;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbc.connectionDemo.model.Student;
import com.jdbc.connectionDemo.utility.DBConnection;

public class JDBCExample {

	// 1. INSERT OPERATION

	public void insert(Student s) {

		try (Connection con = DBConnection.getConnection()) {

			String sqlQuery = "insert into jdbc_connection values(?,?,?)";

			PreparedStatement ps = con.prepareStatement(sqlQuery);

			ps.setInt(1, s.getStno());
			ps.setString(2, s.getStname());
			ps.setInt(3, s.getMarks());

			int n = ps.executeUpdate();

			if (n > 0) {
				System.out.println(n + " row(s) inserted");
			} else {
				System.out.println("Something went wrong!");
			}

			ps.close();

		} catch (Exception e) {

			System.out.println(e);

		}
	}

	// 2. SELECT OPERATION

	public void selectData() {

		try (Connection con = DBConnection.getConnection()) {

			PreparedStatement ps = con.prepareStatement("select * from jdbc_connection");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				System.out.println(rs.getInt(1) + " : " + rs.getString(2) + " : " + rs.getInt(3));
			}

			rs.close();
			ps.close();

		} catch (Exception e) {

			System.out.println(e);

		}
	}

	// 3. STORED PROCEDURE

	public void callProcedure() {

		try (Connection con = DBConnection.getConnection()) {

			CallableStatement cs = con.prepareCall("{call new_procedure(?)}");

			cs.registerOutParameter(1, java.sql.Types.INTEGER);

			cs.execute();

			int n = cs.getInt(1);

			System.out.println(n);

			cs.close();

		} catch (Exception e) {

			System.out.println(e);

		}
	}

}
