package collections;

import java.util.TreeSet;

public class NavigableSetDemo {
	
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();
		ts.add(56);
		ts.add(22);
		ts.add(55);
		ts.add(45);
		ts.add(13);
		ts.add(99);
		ts.add(12);
		ts.add(32);
		System.out.println("Set : " + ts);
		System.out.println(ts.lower(56));
		System.out.println(ts.floor(45));
		System.out.println(ts.higher(55));
		System.out.println(ts.ceiling(12));
		System.out.println(ts.subSet(13, 55));
		System.out.println(ts.headSet(56));
		System.out.println(ts.tailSet(32));
		System.out.println(ts.descendingSet());
		System.out.println(ts.pollFirst());
		System.out.println(ts.pollLast());
		System.out.println(ts);
	}

}
