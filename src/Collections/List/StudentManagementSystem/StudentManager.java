package Collections.List.StudentManagementSystem;

import java.util.ArrayList;
import java.util.Iterator;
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

    public void removeFailedStudent(int minMarks){
        Iterator<Student> itr = students.iterator();

        int removedCount = 0;

        while(itr.hasNext()){
            Student s = itr.next();
            if(s.getMarks() < minMarks){
                itr.remove();
                removedCount++;
            }
        }
        System.out.println(removedCount+" students removed with less than "+minMarks);
    }

//    Export to list to fixed Student[] args

    public Student[] exportToArray(){
        return students.toArray(new Student[0]);
    }



}
