package Arrays;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.println("Enter number of Students: ");
        int num = sc.nextInt();

        Student[] students = new Student[num];

        for(int i=0; i<num; i++){
            students[i] = new Student();
            System.out.println("Enter Student details: "+(i+1));

            System.out.print("Enter name: ");
            String name = sc.next();
            students[i].setName(name);

            System.out.print("Enter Roll: ");
            int roll =  sc.nextInt();
            students[i].setRoll(roll);

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();
            students[i].setMarks(marks);

            System.out.println("-----------------------------");
        }

        for(Student student: students){
            student.getStudentDetails();
        }


        System.out.println("Student search by roll no: ");
        System.out.println("Enter Roll no: ");
        int roll = sc.nextInt();

        boolean found = false;

        for(Student student: students){
            if(student.getRoll() == roll){
                System.out.println("Student found: ");
                student.getStudentDetails();
                found = true;
                break;
            }
        }

        if(!found){
            System.out.println("Student with this roll "+roll+ " not found.");
        }


        sc.close();

    }

}
