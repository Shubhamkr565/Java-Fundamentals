package Set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class isDuplicateExist {
	
	public static boolean isDuplicateExit(int[] arr) {
		Set<Integer> set = new HashSet<>();
		
		for(int num: arr) {
			if(!set.add(null)) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		
//		List<Integer> list = new ArrayList<>(List.of(10,24,56,3,2,10,5,67,56));
//		
//		Set<Integer> set = new HashSet<>(list);
//		boolean isDuplicateExist = false;
//		
//		if(list.size() != set.size()) {
//			isDuplicateExist = true;
//		}
//		System.out.println(isDuplicateExist);
		
		
		
		int[] arr = {10, 24, 56, 3, 2, 10, 5, 67, 56};
		
		System.out.println(isDuplicateExit(arr));
	}
}
