package com.StudentManagementSystem;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		StudentManager manager = new StudentManager();
		
		while(true) {
			System.out.println("\n -- Student Management System...");
			System.out.println("1. Add Student");
			System.out.println("2. Display All Students");
			System.out.println("3. Show top Scorer");
			System.out.println("4. Show lowest Score");
			System.out.println("5. Remove Failed Students (Marks<400)");
			System.out.println("6. Export list to array and print");
			System.out.println("7. Exit");
			
			System.out.println("Enter Your Choice");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter roll no:");
				int roll = sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter Name: ");
				String name = sc.nextLine();
				
				
				System.out.println("Enter marks:");
				int marks =  sc.nextInt();
				
				Student s = new Student(roll, name, marks);
				manager.addStudent(s);
				break;
				
			case 2:
				manager.displayAllStudent();
				break;
				
			case 3:
				System.out.print("Top Score: "+manager.getTopScores());
				break;
			
			case 4: 
				System.out.println("Low Score: "+manager.getLowScore());
				break;
				
			case 5:
				manager.removeFailedStudent(400);
				break;
			
			case 6:
				Student[] arr = manager.exportToArray();
				System.out.println("Export Array length: "+arr.length);
				
				for(Student student: arr) {
					System.out.println(student);
				}
				break;
				
			case 7:
				System.out.println("Exiting ... Thank you");
				sc.close();
				return;
			
			default:
				System.out.println("Invalid choice: Please enter 1 to 7.");
				
			}
		}
	}
}
