package com.nt.tejsa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQlExceptionExample {
	public static void main(String[] args) {
		try {
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "admin");
			System.out.println("data eroor problem:");
		} catch (SQLException e) {
			System.out.println("DateBase errr resolve:" + e.getMessage());
		}

	}

}
