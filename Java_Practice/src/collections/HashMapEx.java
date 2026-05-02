package collections;

import java.util.HashMap;

public class HashMapEx {
	public static void main(String[] args) {
		
		HashMap<Integer, Integer> hs = new HashMap<>();
		hs.put(null, null);
		hs.put(null, 22);
		hs.put(1, null);
		hs.put(2, null);
		System.out.println(hs);
		System.out.println(hs.get(2));
		
	}

}
