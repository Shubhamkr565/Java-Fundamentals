package Set;

import java.util.HashSet;

public class hashsetA {

	
	
	
	public static void main(String[] args) {
		HashSet<Integer> hs = new HashSet<>();
		
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(50);
		hs.add(null);
		hs.add(null);
		
		 // Checking contains (very fast O(1))
        System.out.println("Contains 30? " + hs.contains(30));
        System.out.println("Contains 50? " + hs.contains(80));
		
		for(Integer h: hs) {
			System.out.println(h+" ");
		}
		
	}
}
