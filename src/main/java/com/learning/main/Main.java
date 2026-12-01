package com.learning.main;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

	public static void main(String[] args) throws SQLException {
		
		// jdbc:mysql://localhost:3306/ducat
		
//		try {
//			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat", "root", "Yogesh@123");
//			Statement stmt = connection.createStatement();
//			
//			stmt.executeUpdate("insert into employee(id, name, gender, salary) values(8, 'Yogesh', 'male', 40000)");
//			
//			System.err.println("insert into employee(id, name, gender, salary) values(8, 'Yogesh', 'male', 40000)");
//			System.out.println("Congrate.........");
//
//		
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat", "root", "Yogesh@123").createStatement().executeUpdate("insert into employee(id, name, gender, salary) values(11, 'Mahesh', 'male', 90000)");
		
		System.out.println("Congrate.........");
		

	}

}
