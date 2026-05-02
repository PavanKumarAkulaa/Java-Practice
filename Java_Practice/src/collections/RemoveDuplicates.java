package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class RemoveDuplicates {
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,2,5,3,5,7,8,1,23);
		System.out.println(" List With duplicated :"+list);
		
		Set<Integer> set = new LinkedHashSet<Integer>();
		set.addAll(list);
		
		ArrayList<Integer> newList = new ArrayList<>();
		newList.addAll(set);
		
		System.out.println("Removed duplicated in List :"+newList);
		
		
		List<Integer> list1 = Arrays.asList(1,2,5,3,5,7,8,1,23);
		
		List<Integer> newList1 = list1.stream().distinct().collect(Collectors.toList());
		
		System.out.println(newList1);
	
		/*
		 * for(int l : asList) {
		 * System.out.println(l);
		 * }
		 */
		
		/*
		 * Set<Integer> asSet = new HashSet<>();
		 * for(int l : asList) {
		 * asSet.add(l);
		 * }
		 * 
		 * System.out.println("Removed duplicated :"+asSet);
		 */
	}

}
