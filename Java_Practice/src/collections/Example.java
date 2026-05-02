package collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

public class Example {
	public static void main(String[] args) {
		
		HashMap<Integer,Integer> hs = new HashMap<Integer,Integer>();
		hs.put(1,22);
		hs.put(2,44);
		hs.put(3,23);
		hs.put(5,34);
		hs.put(2,null);
		hs.put(null,null);
		hs.put(null,2);
		hs.put(11, 1);
		System.out.println(hs);
		//hs.remove(5);
		System.out.println(hs);
		
		hs.putIfAbsent(7, 65);
		hs.putIfAbsent(9, 22);
		hs.putIfAbsent(2, 55);
		System.out.println(hs);
		
		/*
		 * Set<Integer> skeys = hs.keySet();
		 * System.out.println("Keys: " + skeys);
		 * 
		 * Iterator<Integer> it = skeys.iterator();
		 * 
		 * while (it.hasNext()) {
		 * Object next = it.next();
		 * Integer integer = (Integer) next;
		 * System.out.println(hs.get(integer));
		 * 
		 * }
		 * System.out.println("=====");
		 * Set<Entry<Integer, Integer>> entrySet = hs.entrySet();
		 * System.out.println("Entry sets : "+entrySet);
		 * 
		 * 
		 * Collection<Integer> va = hs.values();
		 * System.out.println(va);
		 * System.out.println(hs.containsKey(1));
		 * System.out.println(hs.containsValue(44));
		 * 
		 */
	
 	}

}
