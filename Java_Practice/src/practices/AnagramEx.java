package practices;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AnagramEx {
	public static void main(String[] args) {
		String str1 = "listen";
		String str2 = "silent";
		
		boolean equals = str1.chars().sorted().boxed().collect(Collectors.toList()).equals(str2.chars().sorted().boxed().collect(Collectors.toList()));
		
		System.out.println(equals);
		char[] str11 = str1.toLowerCase().toCharArray();
		char[] str22 = str2.toLowerCase().toCharArray();
		Arrays.sort(str11);
		Arrays.sort(str22);
		
		if(Arrays.equals(str11, str22)) {
			System.out.println("Anagram");
		}else {
			System.out.println("not anagram");
		}
		
		//Java 8 feature
		Map<Character, Long> freqMap1 = str1.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		//System.out.println(freqMap1);
		Map<Character, Long> freqMap2 = str2.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		//System.out.println(freqMap2);
		if(freqMap1.equals(freqMap2)) {
			System.out.println("Anagram");
		}else {
			System.out.println("not anagram");
		}
		
	}

}
