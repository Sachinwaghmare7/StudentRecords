package com.Student_Records;

import java.util.Scanner;


public class StudentMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("\n .....Student Management ....!");
			System.out.println("1.Add Student");
			System.out.println("2.view All Student");
			System.out.println("3.Get Student ByID");
			System.out.println("4.Update Student");
			System.out.println("5.Delete Student");
			System.out.println("6.Exit");
			System.out.println("Enter your choice :\n");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("ID");
			 	int id = sc.nextInt();
			 	System.out.println("Name:");
			 	String name  = sc.next();
			 	System.out.println("Email:");
			 	String email = sc.next();
			 	System.out.println("marks:");
			 	double marks = sc.nextDouble();
			 	Student s = new Student(id, name,email,marks);
			 	StudentDAO.addStudent(s);
				
			 	break;
			
			case 2:
				StudentDAO.viewAllStudents();
				
				break;
			
			case 3:
				System.out.println("Enter Student ID:");
				StudentDAO.getStudentById(sc.nextInt());
				
				break;
			case 4:
				System.out.println("ID :");
				id = sc.nextInt();
				sc.nextLine();
				System.out.println("Name :");
				name = sc.next();
				System.out.println("email :");
				email=sc.next();
				System.out.println("marks :");
				marks = sc.nextDouble();
				sc.nextLine();
				StudentDAO.updateStudent(new Student(id, name, email, marks));
				
				break;
			case 5:
				System.out.println("Enter ID to delete Student:");
				StudentDAO.deleteStudent(sc.nextInt());
				
				break;
			
			case 6:
				System.out.println("Existing....");
				
				sc.close();
				System.exit(0);
				break;
			default:
				System.out.println("invalid choice");
				
				
			}
			
		}
	}

}
