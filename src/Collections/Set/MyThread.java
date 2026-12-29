package Set;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class MyThread implements Runnable{

	@Override
	public void run() {
		Set<String> lh = new LinkedHashSet<>(List.of("Ram", "Shyam", "Amit"));

		System.out.println("\nLinkedHashSet Data: (insertion order)");
		for (String s : lh) {
			System.out.print(s + " ");
		}
		
	}

}
