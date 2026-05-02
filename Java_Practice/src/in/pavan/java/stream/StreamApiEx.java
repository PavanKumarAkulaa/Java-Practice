package in.pavan.java.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiEx {
	
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		
		for(int i=1; i<=100;i++) {
			list.add(i);
		}
		
		//System.out.println(list);
		
		/*
		 * for(int i : list) {
		 * System.out.println(i);
		 * }
		 */
		 List<Integer> collect = list.stream().filter(i -> i%2 ==1).collect(Collectors.toList());
		System.out.println(collect);
		System.out.println("--------");
		list.forEach(i -> System.out.println("for each " + i));
		
		list.stream().forEach(System.out::println);
		System.out.println("=====");
		 list.stream().filter(n -> n%2 == 0).forEach(n -> System.out.println(n));
		
		Integer[] array = list.stream().toArray(Integer[]::new);
		 System.out.println("---"+array[99]);
		 
		  System.out.println(list.stream().filter(i -> i%10 == 0)
		  .findFirst().orElse(null));
		  
		  Optional<Integer> reduce = list.stream().reduce((a,b)->a+b);
		  System.out.println("reduce " + reduce);
		  
		  List<Integer> list1 = Arrays.asList(120,23,12,15,3,4);
		  list1.stream().map(s -> s + "").filter(s -> s.startsWith("1")).forEach(System.out::println);
		 
		  
		  String s1 = "mangaraju    pavan ku  mar      akula";
		  
		  Map<Character, Long> characterFrequency = s1.chars().filter(c -> c != ' ').mapToObj(c -> (char) c)
		  			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		  
		  characterFrequency.forEach((character,frequency) -> System.out.println("'" + character + "' ->" + frequency));
		  
		  
		  //remove the spaces from string
		  s1.chars().mapToObj(c -> (char) c).filter(Character::isLetter).forEach(System.out::print);
		  System.out.println("   ");
		  //sum of even numbers
		  List<Integer> list3 = Arrays.asList(1,2,3,4,5,6);
		  int sum = list3.stream().filter(n -> n%2 ==0).mapToInt(Integer::intValue).sum();
		  System.out.println("Sum of even numbers : "+ sum);
		  
		  //changing to Upper case separated by comma ,
		  List<String> stringList = Arrays.asList("dog","cat","ant","lion");
		  String collect2 = stringList.stream().map(String::toUpperCase).collect(Collectors.joining(","));
		  System.out.println(collect2);
		  
		 //summarizing valuesE
		  List<Integer> list4 = Arrays.asList(1,2,3,4,5,6);
		  IntSummaryStatistics stats = list4.stream().collect(Collectors.summarizingInt(Integer::intValue));
		  System.out.println(stats);
		  System.out.println(stats.getMax());
		  
		  String str = "Hello World the world is good hello world Hello";
		Optional<String> first = Arrays.stream(str.split("\\s+")).map(s -> s.toLowerCase())
				  .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
				  .entrySet().stream().sorted(Comparator.comparing(Map.Entry<String,Long>::getValue).reversed().thenComparing(Map.Entry::getKey))
				  .map(Map.Entry::getKey).findFirst();

		  System.out.println(first);
		  
		  String ab = "Hello";
		  String reversed = ab.chars().mapToObj(c -> (char) c).reduce("",(a,b) -> b+a, String::concat);
		  System.out.println(reversed);
	}

}
