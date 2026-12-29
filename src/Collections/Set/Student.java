package Set;

public class Student implements Comparable<Student> {

	private int roll;
	private String name;
	private double marks;
	
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
// java.util.Comparator // Write the sorting logic outside the class externalize the sorting logic
	
	//public int compare(Object obj1, Object obj2)
	
	
// java.lang.Comparable // write the sorting logic within the class
	
	// public int compareTo(Object obj)
	public Student(int roll, String name, double marks) {
		super();
		this.roll = roll;
		this.name = name;
		this.marks = marks;
	}


	public int getRoll() {
		return roll;
	}


	public void setRoll(int roll) {
		this.roll = roll;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getMarks() {
		return marks;
	}


	public void setMarks(double marks) {
		this.marks = marks;
	}


	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return 0;
	}


	
	
	
}
