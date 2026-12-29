package Set;

import java.util.Comparator;

public class MyMarksComp implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		
		return Double.compare(s1.getMarks(), s2.getMarks());
		
	
	}

}
