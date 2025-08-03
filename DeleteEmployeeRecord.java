package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteEmployeeRecord {

	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";

	public static void main(String[] args) {
		try (Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
				Statement statement = connection.createStatement()) {
			String sqlQuery = "delete from employee where ename='nasima'";
			int rowsAffected = statement.executeUpdate(sqlQuery);
			if (rowsAffected == 1) {
				System.out.println("Record deleted successfully!");
			} else {
				System.out.println("Failure to delete record.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
