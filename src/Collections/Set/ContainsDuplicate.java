//Task: Given an integer array, return true if any value appears at least twice,
// and false if every element is unique.
//Example: [1, 2, 3, 1] → true | [1, 2, 3, 4] → false
//HashSet Pattern: Add elements one by one; if an element is already present, return true immediately.

package Collections.Set;

import java.util.HashSet;

public class ContainsDuplicate {

    public static void main(String[] args) {
        int[] arr = {1,2,3,1};

        HashSet<Integer> hs = new HashSet<>();

        for(int i=0; i<arr.length; i++){
//            hs.add(arr[i]);
            if(!hs.add(arr[i])){
                System.out.println(true);
                return;
            }
        }

//        if(arr.length == hs.size()){
//            System.out.println(false);
//        }else{
//            System.out.println(true);
//        }
        System.out.println(false);
    }
}
