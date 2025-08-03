package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertMultipleRecordsDynamicInput {

	static final String jdbc_url = "jdbc:mysql://localhost:3306/advjava";
	static final String userName = "root";
	static final String password = "Kousar@1";

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in);
				Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
				Statement statement = connection.createStatement();) {
			System.out.println("Enter number of records to insert: ");
			int numberOfRecords = scanner.nextInt();
			for (int i = 0; i < numberOfRecords; i++) {
				System.out.println("Enter Details for Record " + (i + 1) + " : ");
				System.out.println("Enter Employee number: ");
				int eno = scanner.nextInt();
				System.out.println("Enter Employee name: ");
				String ename = scanner.next();
				System.out.println("Enter Employee salary: ");
				double esal = scanner.nextDouble();
				System.out.println("Enter Employee address:");
				String eaddr = scanner.next();
				String insertQuery = "insert into employee(eno, ename, esal, eaddr) values" + "(" + eno + ",'" + ename
						+ "'," + esal + ",'" + eaddr + "')";
				int rowsAffected = statement.executeUpdate(insertQuery);
				if (rowsAffected == 1) {
					System.out.println("Record "+(i+1)+" successfully!");
				} else {
					System.out.println("Record "+(i+1)+" failure.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
