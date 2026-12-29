package Set;

import java.util.ArrayList;
import java.util.List;

public class UsingString {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>(List.of("Programm"));
		
		StringBuilder sb = new StringBuilder(list.get(0));
		StringBuffer sbb = new StringBuffer(list.get(0));
		
		sb.append("ing");
		System.out.println(sb.toString());
		
		sbb.append("inggg");
		System.out.println(sbb.toString());
		
		
	}
}

