package Set;

import java.util.HashSet;
import java.util.Set;

public class Demo {

	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>();

		System.out.println(set.add(null));
		System.out.println(set.add(10));
		System.out.println(set.add(null));
		
	}
}