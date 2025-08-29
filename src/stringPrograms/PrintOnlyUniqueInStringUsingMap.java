package stringPrograms;

import java.util.HashMap;
import java.util.Map.Entry;

public class PrintOnlyUniqueInStringUsingMap {

	public static void main(String[] args) {
		String s = "JharkhAnd";
		String s1 = s.toLowerCase();
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		for (int i = 0; i < s1.length(); i++) {
			if (map.containsKey(s1.charAt(i))) {
				map.put(s1.charAt(i), map.get(s1.charAt(i)) + 1);
			} else {
				map.put(s1.charAt(i), 1);
			}
		}
		for (Entry<Character, Integer> m : map.entrySet()) {
			if (m.getValue() == 1) {
				System.out.println(m.getKey() + "=" + m.getValue() + " ");
			}

		}

	}

}
