package com.Student_Records;
import java.sql.*;


public class DBConnection {
	public static Connection getConnection() {
		Connection con  = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/student_records?useSSL=false&serverTimerzone=UTC",
					"root",
					"Unlucky@123");
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return con;
	}

}
