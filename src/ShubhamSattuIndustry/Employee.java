package ShubhamSattuIndustry;

import java.util.Scanner;

public class Employee {

    public void getEmpDetails(Employee[] empArray) {
        if (empArray == null) {
            System.out.println("No employees added yet.");
            return;
        }
        System.out.println("Employee Details:");
        for (int i = 0; i < empArray.length; i++) {
            if (empArray[i] != null) {
                System.out.println("Employee " + (i + 1) + ": " + empArray[i].toString());
            } else {
                System.out.println("No data available");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Manager m1 = new Manager();
        AddNewEmployee addEmp = new AddNewEmployee();
        SearchEmp searchEmp = new SearchEmp();

        Employee[] empArray = null; // Shared across all menu options
        int choice;

        System.out.println("Welcome to Shubham Sattu Industry....");

        do {
            System.out.println("\nEnter Your Choice:");
            System.out.println("1. Add New Employee.");
            System.out.println("2. Display All Employees.");
            System.out.println("3. Search Employee by Name.");
            System.out.println("4. Exit....");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Number of Employees: ");
                    int num = sc.nextInt();
                    empArray = new Employee[num];
                    addEmp.addNewEmployee(empArray);
                    break;
                case 2:
                    m1.getEmpDetails(empArray);
                    break;
                case 3:
                    if (empArray == null) {
                        System.out.println("No employees added yet.");
                    } else {
                        searchEmp.SearchEmployeeByName(empArray);
                    }
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 to 4.");
            }
        } while (choice != 4);

        sc.close();
    }
}
