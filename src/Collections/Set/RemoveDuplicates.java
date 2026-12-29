package Set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {
	
	

	public static void main(String[] args) {
		List<String> list = new ArrayList<>(List.of("delhi", "mumbai", "chennai", "delhi", "kolkata", "mumbai"));
		System.out.println("\nList Data: (original)");

		for (String s : list) {
			System.out.print(s + " ");
		}

		Set<String> hs = new HashSet<>(list);
		System.out.println("\nHashSet Data: (unordered) ");
		for (String s : hs) {
			System.out.print(s + " ");
		}

		Set<String> lh = new LinkedHashSet<>(list);

		System.out.println("\nLinkedHashSet Data: (insertion order)");
		for (String s : lh) {
			System.out.print(s + " ");
		}

	}

}
