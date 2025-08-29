package Arrayprograms;

import java.util.HashMap;
import java.util.Map.Entry;

public class PrintOnlyDuplicatesUsingMap {

	public static void main(String[] args) {
		int[] a = { 1, 3, 1, 3, 4, 5 };

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for(int i=0;i<a.length;i++) {
			if(map.containsKey(a[i])) {
				map.put(a[i], map.get(a[i])+1);
			}
			else {
				map.put(a[i],1);
			}
		}
		for (Entry<Integer, Integer> m : map.entrySet()) {
			if(m.getValue()>1) {
				System.out.print(m.getKey()+"="+m.getValue()+" ");
			}
			
		}

	}

}
