package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertEmployeeRecords {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";
	
	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
				Statement statement = connection.createStatement()){
			String sqlQuery = "insert into employee(eno, ename, esal, eaddr) "
					+ "values (111, 'kousar',50000,'hyd')";
			int rowsAffected = statement.executeUpdate(sqlQuery);
			if(rowsAffected == 1) {
				System.out.println("Record inserted successfully!");
			}else {
				System.out.println("Failure to insert record.");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
