package Arrays;

import java.util.Scanner;

public class JaggedArray {

    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);


            System.out.println("Enter number of students");
            int studentCount= sc.nextInt();


            int[][] marks = new int[studentCount][];


            //for each student

            for(int i=0;i<studentCount;i++) {

                System.out.println("Enter number of subject for the student "+(i+1)+" :");

                int subjectCount= sc.nextInt();

                marks[i] = new int[subjectCount];

                System.out.println("Enter marks of student "+(i+1));

                for(int j=0;j<subjectCount;j++) {

                    System.out.println("Enter marks for the subject: "+(j+1));
                    marks[i][j]= sc.nextInt();

                }
            }


            System.out.println("Student Marks");


            for(int i=0;i<marks.length;i++) {

                System.out.println("Student "+(i+1));

                for(int j=0;j<marks[i].length;j++) {


                    System.out.println(marks[i][j]+" ");
                }

                System.out.println();


            }

            sc.close();

        }






}
