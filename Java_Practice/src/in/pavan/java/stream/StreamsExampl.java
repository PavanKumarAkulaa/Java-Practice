package in.pavan.java.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;


import array.increaseASize;

public class StreamsExampl {
	
	public static void main(String[] args) {
		
		String str = "PavanKumar";
		Map<Character, Long> collect = str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(collect);
		
		List<Integer> list = Arrays.asList(1,4,33,22,44,23,76,34,33);
		List<Integer> list2 = Arrays.asList(1,3,44,2,3,1,23,54,47,98,44);
		
		List<Integer> list3 = Arrays.asList(1,2,2,4,44,2,3,4,1,23,54,47,47,98,44);
		
		List<String> names = Arrays.asList("Pavan","Kumar","Pavan","Raju","Varun");
		Map<String, Long> mapCollect = names.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println("Sequence of words :" + mapCollect);
		Stream<Integer> stream1 = list2.stream();
		 // call the distinct() of Stream
	    // to remove duplicate elements
		//Stream<Integer> distinct1 = stream1.distinct();
		//List<Integer> collect = distinct1.collect(Collectors.toList());
		//System.out.println(collect);
		//list.forEach(c -> System.out.println(c));
		System.out.println("=======");
		//list3.stream().distinct().collect(Collectors.toList()).forEach(System.out::println);
		
		Stream<Integer> stream2 = list.stream();
		List<Integer> collect2 = stream2.sorted().collect(Collectors.toList());
		System.out.println(collect2);
		
		System.out.println("-==-==-==-");
		Stream<Integer> map2 = stream1.map(n -> n*2);
		map2.forEach(d -> System.out.println(d));
		
		System.out.println("====");
		Stream<Integer> fil = list.stream().filter(i -> i%2 ==1);
		Stream<Integer> map = fil.map(n -> n*3);
		map.forEach(a -> System.out.println(a));
		//Stream<Integer> sorted = list.stream().sorted();
		
		//System.out.println(stream.count());
		System.out.println("---");
		
		list.stream()
		    .filter(n -> n%2 == 0)
		    .sorted().map(s -> s*2)
		    .forEach(d -> System.out.println(d));
		
		//reuse the stream using Supplier functional interface
		/*
		 * Stream<Integer> streamList = list.stream();
		 * streamList.forEach(n -> System.out.println(n));
		 * 
		 * long count = streamList.filter(num -> num == 33).count();
		 * System.out.println(count);
		 */
		
		Supplier<Stream<Integer>> streamList = () -> list.stream();
		streamList.get().forEach(n -> System.out.println(n));
		 
		long count = streamList.get().filter(num -> num == 33).count();
		System.out.println(count);
		
		//2nd example
		Supplier<Stream<String>> namesStream = () -> names.stream();
		namesStream.get().forEach(n -> System.out.println(n));
		 
		List<String> listCollect = namesStream.get().filter(name -> "Pavan".equals(name)).collect(Collectors.toList());
		System.out.println(listCollect);
		
		namesStream.get().collect(Collectors.toSet()).forEach(n -> System.out.println(n));
		
		System.out.println("=================="); 
		//name start with P
		List<String> nameList = names.stream().filter(name -> name.startsWith("P")).collect(Collectors.toList());
		
		nameList.forEach(s -> System.out.println(s));
		
		System.out.println("===================");
		//find duplicate words in string with their count
		String input = "Testing Program is Testing Program";
		Map<String, Integer> out = new HashMap<>();
		
		String[] inputArr = input.split(" ");
		for(String word : inputArr) {
			//System.out.println(word);
			Integer oldCount = out.get(word);
			//System.out.println(oldCount);
			if (oldCount == null) {
				oldCount = 0;
			}
			//System.out.println(oldCount);
			out.put(word, oldCount+1);
			//System.out.println(oldCount);
		}
		out.forEach((k,v) -> System.out.println(k + "--> " + v));
		
		//Java 8 streams
		Map<String, Long> collect3 = Arrays.asList(inputArr).stream().map(word -> word.toLowerCase())
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println("collect3   " + collect3);
		
		Map<String, Long> collect4 = Arrays.stream(input.toLowerCase().replaceAll("[^a-z ]","").split("\\s+")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println("collect4   " + collect4);
	}

}
