package com.Demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SSI {

	public static void main(String[] args) {
		
		List<SSIEmployee> list = new ArrayList<>();
		
		Scanner sc = new Scanner(System.in);
		int count = 1;
		while(true) {
			
			System.out.println("Enter Employee Detais"+count++);
			
			System.out.println("Enter EmpId: ");
			int id =  sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter EmpName: ");
			String name = sc.nextLine();
			sc.next();
			System.out.println("Enter EmpSalary: ");
			double salary = sc.nextDouble();
			
			
			list.add(new SSIEmployee(id, name, salary));
			
			System.out.println("Add More Employee: (Y/N)");
			String choice = sc.next();
			
			if(choice.equalsIgnoreCase("y")) {
				continue;
			}else {
				break;
			}
		}
		
		while(true) {
			System.out.println("\nDisplay Employee Sorted ways: ");
			
			System.out.println("1. Id Sort: \n 2. Name Sort: \n 3. Salary Sort: ");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1: 
				System.out.println("Sort by Id");
				Collections.sort(list, new SSIEmpl_ID_Comp());
				for(SSIEmployee Emp: list) {
					System.out.print(Emp);
				}
				break;
			case 2:
				System.out.println("Sort by Name: ");
				Collections.sort(list, new SSI_Empl_Name_Comp());
				for(SSIEmployee Emp: list) {
					System.out.print(Emp);
				}
				break;
			case 3: 
				System.out.println("Sort by Salary: ");
				Collections.sort(list, new SSI_Emp_Salary_Comp());
				for(SSIEmployee Emp: list) {
					System.out.print(Emp);
				}
				break;
			case 4:
				System.out.println("Exting.....");
				return;
			default:
				System.out.println("Invalid choice:");
				break;
			}
		}
	}
	
	
}
