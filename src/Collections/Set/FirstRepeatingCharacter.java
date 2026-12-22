// Task: Given a string, return the first character
// whose second occurrence appears earliest (or null if all characters are unique).
//Example: "abca" → 'a' | "abccba" → 'c'
//HashSet Pattern: Track seen characters as you scan left to right; the first collision is your answer.


package Collections.Set;

import java.util.HashSet;

public class FirstRepeatingCharacter {

    public static void main(String[] args) {

        String str = "abca";

        HashSet<Character> hs = new HashSet<>();

        for(int i=0; i<str.length(); i++){
            char ch =  str.charAt(i);

            if(!hs.add(ch)){
                System.out.println(ch);
                return;
            }
        }
        System.out.println("null");

    }
}
