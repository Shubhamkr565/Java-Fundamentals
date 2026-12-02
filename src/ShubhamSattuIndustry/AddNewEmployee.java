package ShubhamSattuIndustry;
import java.util.Scanner;

public class AddNewEmployee {

    public void addNewEmployee(Employee[] employee) {
        Scanner sc = new Scanner(System.in);

        for(int i=0; i<employee.length; i++) {
            employee[i] = new Employee();
            System.out.println("Enter Employee Details: "+(i+1));


            System.out.println("Name: ");
            String name =  sc.next();

            System.out.println("SaLary: ");
            int salary = sc.nextInt();

            System.out.println("Work Type: ");
            String work = sc.next();

            employee[i].setName(name);
            employee[i].setSalary(salary);
            employee[i].setWorkType(work);

            System.out.println("New Employee add Successfully.....");
            System.out.println("-----------------------");
        }
    }
}
