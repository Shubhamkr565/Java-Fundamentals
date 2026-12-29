package com.StudentManagementSystem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentManager {


//	Polymorphic reference (List -> ArrayList)
	private List<Student> students = new ArrayList<>();
	
	
//	Add a student
	public void addStudent(Student student) {
		students.add(student);
		System.out.println("student add successfully...");
	}
	
//	display all student
	public void displayAllStudent() {
		if(students.isEmpty()) {
			System.out.println("No student found..");
			return;
		}
		
		for(Student s: students) {
			System.out.println(s);
		}
	}
	
//	find student with highest Marks
	public Student getTopScores() {
		if(students.isEmpty()) {
			return null;
		}
		Student top= students.get(0);
		
		for(Student s: students) {
			if(s.getMarks() > top.getMarks()) {
				top = s;
			}
		}
		return top;
	}
	
//	find student with lowest marks
	public Student getLowScore() {
		if(students.isEmpty()) {
			return null;
		}
		Student low = students.get(0);
		for(Student s: students) {
			if(s.getMarks() < low.getMarks()) {
				low = s;
			}
		}
		return low;
	}
	
	
//	Safe remove using Iterator (avoids concurrentModificationException)
	public void removeFailedStudent(int minMarks) {
		Iterator<Student> itr = students.iterator();
		int removedCount= 0;
		
		while(itr.hasNext()) {
			Student s = itr.next();
			if(s.getMarks() < minMarks) {
				itr.remove();
				removedCount++;
			}
		}
		System.out.println(removedCount+" students removed with less than "+minMarks);
	}
	
//	Export to list to fixed Student[] args;
	
	public Student[] exportToArray() {
		return students.toArray(new Student[0]);
	}
	
}
