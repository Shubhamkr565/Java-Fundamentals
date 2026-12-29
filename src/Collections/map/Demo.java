package map;

import java.awt.RenderingHints.Key;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Demo {

	public static void main(String[] args) {
		
		Map<String, Student> students = new HashMap<>();
		
		students.put("Delhi", new Student(10, "m1", 980));
		students.put("Pune", new Student(11, "n2", 897));
		students.put("Bihar", new Student(8, "s1", 999));
		students.put("Punjab", new Student(14, "p1", 900));
		students.put("Up", new Student(117, "e2", 890));
		students.put("Mp", new Student(19, "r1", 971));
		
		
	}
}
