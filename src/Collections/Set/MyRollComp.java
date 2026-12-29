package Set;

import java.util.Comparator;

public class MyRollComp implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
//		return Integer.compare(o1.getRoll(), o2.getRoll());
		
//		if(o1.getRoll() > o2.getRoll()) {
//			return +1;
//		}else if(o1.getRoll() < o2.getRoll()) {
//			return -1;
//		}else {
//			return 0;
//		}
		
		return o1.getRoll() - o2.getRoll();
		
		
		
		
	}

}

// java.lang.Comparable : public int compareTo(Object )
// java.util.Comparator : public int compare(Object o1, Object o2)