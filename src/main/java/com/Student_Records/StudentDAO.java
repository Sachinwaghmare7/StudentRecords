package com.Student_Records;
import java.sql.Connection;
import java.sql.*;

public class StudentDAO {
	public static void addStudent(Student s) {
		
		try(Connection con = DBConnection.getConnection()) {
			String sql = "insert into student values (?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1,s.getId());
			ps.setString(2,s.getName());
			ps.setString(3,s.getEmail());
			ps.setDouble(4,s.getMarks());
			
			ps.executeUpdate();
			System.out.println("student added succsessfully");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void viewAllStudents() {
		try(Connection con = DBConnection.getConnection()){
			String sql ="Select * from student";
		PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			System.out.println("\nID    Name    Email    Marks");
			System.out.println("...........................................................");
			while(rs.next()) {
				System.out.println(rs.getInt("id") + " " +
								   rs.getString("name")+ "  "+
								   rs.getString("email")+ " "+
								   rs.getDouble("marks"));
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	// this class use to get student information by id
	
	public static void getStudentById(int id) {
		try(Connection con = DBConnection.getConnection()){
			String sql = "select * from student where id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println("\n Student Found :");
				System.out.println("ID    :"+
				rs.getInt("id"));
				System.out.println("Name    :"+
						rs.getString("name"));
				System.out.println("Email    :"+
						rs.getString("email"));
				System.out.println("Marks    :"+
						rs.getDouble("marks"));
			}else {
				System.out.println("Student not Found!");
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	    
	
	// update the student information // records
	public static void updateStudent(Student s) {
		try(Connection con  = DBConnection.getConnection()){
			String sql = "update student set name =?, email = ?, marks=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1,s.getName());
			ps.setString(2,s.getEmail());
			ps.setDouble(3,s.getMarks());
			ps.setInt(4,s.getId());
			
			int row = ps.executeUpdate();
			if(row > 0) 
				System.out.println("Student Updated!");
			else
				System.out.println("Student not Updated");
			
		
			
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("Update failed: " + e.getMessage());
			
		}
	}
	
	public static void deleteStudent(int id) {
		try(Connection con = DBConnection.getConnection()){
			String sql = "delete from Student where id = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			int row = ps.executeUpdate();
			if(row >0) {
				System.out.println("Student Delete!");
				
			}else {
				System.out.println("Student not deleted this id no student not present in record...!");
			}
				
			}catch(Exception e) {
				e.printStackTrace();
		}
	}
	
}
