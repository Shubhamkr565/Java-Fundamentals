package ShubhamSattuIndustry;

public class Employee {

    private String Name;
    private int salary;
    private String WorkType;


    public Employee() {

    }

    public Employee(String name, int salary, String workType) {
        Name = name;
        this.salary = salary;
        WorkType = workType;
    }


    public String getName() {
        return Name;
    }


    public void setName(String name) {
        Name = name;
    }


    public int getSalary() {
        return salary;
    }


    public void setSalary(int salary) {
        this.salary = salary;
    }


    public String getWorkType() {
        return WorkType;
    }


    public void setWorkType(String workType) {
        WorkType = workType;
    }


    public String toString() {
        return "Employee(name = "+getName()+", Salary: "+getSalary()+", WorkType: "+getWorkType()+").";
    }



}
