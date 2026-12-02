package ShubhamSattuIndustry;
import java.util.Scanner;

public class SearchEmp {
    Scanner sc = new Scanner(System.in);


    public void SearchEmployeeByName(Employee[] employees) {
        System.out.print("Enter Employee Name: ");
        String searchName = sc.next();

        boolean found = false;

        for (Employee emp : employees) {
            if (emp != null && emp.getName().equalsIgnoreCase(searchName)) {
                System.out.println("Employee Found: Name: " + emp.getName() + ", Salary: " + emp.getSalary()
                        + ", Work Type: " + emp.getWorkType());
                found = true;
                break;
            }
        }

        if(!found) {
            System.out.println("Employee not found......");
        }
    }


}
