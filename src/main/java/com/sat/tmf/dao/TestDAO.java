package com.sat.tmf.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestDAO {

	private static final String DB_URL = "jdbc:mysql://localhost:3306/10623_hire_a_driver";
	private static final String USER = "root";
	private static final String PASSWORD = "root";

	public Connection getConnection() {
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
			if (conn != null) {
				System.out.println("Connected to the MySQL database!");
			}
			return conn;
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return conn;

	}
}
