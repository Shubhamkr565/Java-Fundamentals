package Set;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicate2 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>(List.of("delhi", "mumbai", "chennai", "delhi", "kolkata", "mumbai"));
		
		Set<String> lhs = new LinkedHashSet<>(list);
		
		System.out.println("Remove Duplicate and also preserving insertion order");
		for(String s: lhs) {
			System.out.print(s+" ");
		}
	}
}
