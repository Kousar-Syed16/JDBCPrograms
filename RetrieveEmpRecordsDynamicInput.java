package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RetrieveEmpRecordsDynamicInput {

	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";

	public static void main(String[] args) {
		try (
				Scanner s = new Scanner(System.in);
				Connection con = DriverManager.getConnection(jdbc_url, userName, password);
				Statement st = con.createStatement()) {
			System.out.println("Enter the esal value: ");
			double esalVal = s.nextDouble();
			String selectQuery = "select * from employee where esal>"+esalVal;
			ResultSet rs = st.executeQuery(selectQuery);
			System.out.println("ENO\tENAME\tESAL\tEADDR");
			System.out.println("-------------------------------");
			while (rs.next()) {
				int eno = rs.getInt(1);
				String ename = rs.getString(2);
				double esal = rs.getDouble(3);
				String eaddr = rs.getString(4);
				System.out.println(eno + "\t" + ename + "\t" + esal + "\t" + eaddr);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}

