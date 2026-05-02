package in.pavan.java.lambda;

//a simple program to demonstrate the use of stream in java
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.*;

class Demo {
	public static void main(String args[])
	{
		
		
		// create a list of integers
		List<Integer> number = Arrays.asList(1, 3, 4, 5,8,22,6,23,7);

		// demonstration of map method
		List<Integer> square= number.stream()
									.map(x -> x * x)
									.collect(Collectors.toList());
		System.out.println(square);
		//square.forEach(s -> System.out.println(s));
		
		System.out.println("===============================================");

		// create a list of String
		List<String> names = Arrays.asList(
			"Reflection", "Collection", "Stream");

		// demonstration of filter method
		List<String> result= names.stream()
								.filter(s -> s.endsWith("n"))
								.collect(Collectors.toList());
	
		System.out.println(result);

		// demonstration of sorted method
		List<String> show = names.stream()
								.sorted()
								.collect(Collectors.toList());
	
		System.out.println(show);
		
		System.out.println("====================================================");

		// create a list of integers
		List<Integer> numbers= Arrays.asList(2, 3, 4, 5, 2,22,11,6,4);

		// collect method returns a set
		Set<Integer> squareSet= numbers.stream()
									.map(x -> x * x)
									.collect(Collectors.toSet());
	
		System.out.println(squareSet);
		System.out.println("=================================================");

		// demonstration of forEach method
		number.stream()
			.map(x -> x * x)
			.forEach(y -> System.out.println(y));

		System.out.println("===================================================");
		// demonstration of reduce method
		//number = Arrays.asList(1, 3, 4, 5,8,22,6,23,7);
		int even = number.stream()
						.filter(x -> x % 2 == 0)
						.reduce(0, (ans, i) -> ans + i);

		System.out.println("Even : " + even);
		
		int reducedParams = Stream.of(1, 2, 3)
				  .reduce(10, (a, b) -> a + b, (a, b) -> {
				     return a + b;
				  });
		System.out.println(reducedParams);
		
		int reducedParamss = Stream.of(1, 2, 3)
				  .reduce(10, Integer::sum);
		System.out.println(reducedParamss);
		
		System.out.println("=========================");
		
		int reducedParallel = Arrays.asList(1, 2, 3,4,5,6,7,8,9).parallelStream()
			    .reduce(10, (a, b) -> a + b, (a, b) -> {
			    System.out.println("Thread :" + Thread.currentThread().getName());
			       return a + b;
			    });
		System.out.println(reducedParallel);
		System.out.println("=========================");
		
		
		Stream.iterate(1, element->element+1)  
        .filter(element->element%5==0)  
        .limit(3)  
        .forEach(System.out::println);  
		
		
		// creating a list of Strings 
        List<String> words = Arrays.asList("GFG", "Geeks", "for", 
                                           "GeeksQuiz", "GeeksforGeeks"); 
  
        // The lambda expression passed to 
        // reduce() method takes two Strings 
        // and returns the longer String. 
        // The result of the reduce() method is 
        // an Optional because the list on which 
        // reduce() is called may be empty. 
        Optional<String> longestString = words.stream() 
                                   .reduce((word1, word2) 
                             -> word1.length() > word2.length() 
                                           ? word1 : word2); 
  
        // Displaying the longest String 
        longestString.ifPresent(System.out::println); 
	}
}
