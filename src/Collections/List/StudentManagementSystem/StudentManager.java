package Collections.List.StudentManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {

//     Polymorphic reference   list -> ArrayList
    private List<Student> students = new ArrayList<>();

//    Add a student
    public void addStudent(Student student){
        students.add(student);
        System.out.println("Student added successfully...");
    }

//    display All Student
    public void displayAllStudent(){
        if(students.isEmpty()){
            System.out.println("No student found...");
            return;
        }
        for(Student student: students){
            System.out.println(student);
        }
    }

//    find student with highest marks
    public Student getTopScore(){
        if(students.isEmpty()){
            return null;
        }
        Student top = students.get(0);
        for(Student student: students){
            if(student.getMarks()>top.getMarks()){
                top = student;
            }
        }
        return top;
    }

//    Find student with lowest marks
    public Student getLowScore(){
        if(students.isEmpty()){
            return null;
        }
        Student low = students.get(0);

        for(Student s: students){
            if(s.getMarks()<low.getMarks()){
                low = s;
            }
        }
        return low;
    }

//    Safe remove usng Iterator (Avods concurent Modification Exception)




}
