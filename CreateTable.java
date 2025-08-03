package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	static final String driver_name = "com.mysql.cj.jdbc.Driver";
	static final String jdbc_URL = "jdbc:mysql://localhost:3306/advjava";
	static final String username = "root";
	static final String password = "Kousar@1";
	
	public static void main(String[] args) {
		Connection con=null;
		Statement st=null;
		try {
		//1. load and register the driver
		Class.forName(driver_name);
		
		//2. establish connection to the database
		con = DriverManager.getConnection(jdbc_URL, username, password);
		
		//3. create statement object
		st = con.createStatement();
				
		String sqlQuery="CREATE TABLE IF NOT EXISTS EMPLOYEE("
		+"ENO INT AUTO_INCREMENT PRIMARY KEY,"
			+"ENAME VARCHAR(100),"
				+"ESAL DECIMAL(10,2),"
					+"EADDR VARCHAR(100)"+")";
		
		//4. send our sql query to the database
		st.execute(sqlQuery);
		System.out.println("Employee table created");
		
		//5. close the connection
		con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}finally {
			if(st!=null) {
				try {
					st.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					con.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
