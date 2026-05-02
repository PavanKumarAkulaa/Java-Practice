package collections;

import java.util.TreeMap;

public class NavigableMapDemo {
	public static void main(String[] args) {
		TreeMap<Integer, Integer> tm= new TreeMap<>();
		tm.put(11, 22);
		tm.put(56, 10);
		tm.put(58, 78);
		tm.put(24, 14);
		tm.put(99, 11);
		tm.put(89, 32);
		tm.put(67, 76);
		tm.put(48, 38);
		tm.put(74, 94);
		tm.put(19, 31);
		System.out.println("Map : "+tm);
		System.out.println(tm.lowerEntry(56));
		System.out.println(tm.floorEntry(29)); 
		System.out.println(tm.higherEntry(56));
		System.out.println(tm.ceilingEntry(48));
		System.out.println(tm.lowerKey(99));
		System.out.println(tm.floorKey(22));
		System.out.println(tm.higherKey(58));
		System.out.println(tm.ceilingKey(74));
		System.out.println(tm.firstEntry());
		System.out.println(tm.lastEntry());
		System.out.println(tm.firstKey());
		System.out.println(tm.lastKey());
		System.out.println(tm.pollFirstEntry());
		System.out.println(tm.pollLastEntry());
		System.out.println(tm.subMap(11, 67));
		System.out.println(tm.headMap(76));
		System.out.println(tm.tailMap(22));
		System.out.println(tm.descendingMap());
		
		
	}

}
