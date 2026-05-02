package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class HasMapSort {
	
		

	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<>();
		map.put("Pavan", 20);
		map.put("Arun", 30);
		map.put("Varun", 10);
		map.put("Charan", 50);
		map.put("Kiran", 20);
		
		TreeMap<String, Integer> sort = new TreeMap<>(map);
		
		System.out.println("With out sort " +map);
		System.out.println("With Sort " +sort);
		
		TreeMap<String, Integer> reverseOrder = new TreeMap<>(Collections.reverseOrder());
		reverseOrder.putAll(map);
		System.out.println("reverse order "+ reverseOrder);
		
		
	  //java streams
		LinkedHashMap<String, Integer> collect = map.entrySet().stream().sorted(Collections.reverseOrder(Entry.comparingByKey())).collect(Collectors.toMap(Entry::getKey, Entry::getValue,(e1,e2)-> e2, LinkedHashMap::new ));
		System.out.println("Reverse :" + collect);
		LinkedHashMap<String, Integer> sortedHashMap = map.entrySet()
				.stream()
				.sorted(Entry.comparingByKey())   //.sorted(Collections.reverseOrder(Entry.comparingByKey())) for reverse order
				.collect(Collectors.toMap(Entry::getKey, Entry::getValue, (e1,e2) -> e2, LinkedHashMap::new));
		
		
		System.out.println("Before Sorting : ");
        
        System.out.println(map);
         
        System.out.println("After Sorting : ");
         
        System.out.println(sortedHashMap);
	}

}
