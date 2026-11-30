package Arrays;

public class Student {

    private String name;
    private int roll;
    private int marks;

    Student(){

    }

    Student(String name, int roll, int marks){
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public void getStudentDetails(){
        System.out.println("Studen Details:.....");
        System.out.println("Name: "+getName());
        System.out.println("Roll: "+getRoll());
        System.out.println("Marks: "+getMarks());

        System.out.println("--------------------------------");
    }
}
