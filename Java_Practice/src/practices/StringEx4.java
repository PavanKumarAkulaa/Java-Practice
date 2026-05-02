package practices;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import array.copyingArray;

import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringEx4 {
	public static void main(String[] args) {
		// occurences of letters
		String str = "Akula Mangaraju pavan Kumar Akula Pavan";

		HashMap<Character, Integer> letterCount = new HashMap<>();

		for (char ch : str.toCharArray()) {
			if (Character.isLetter(ch)) {
				ch = Character.toLowerCase(ch);
				letterCount.put(ch, letterCount.getOrDefault(ch, 0) + 1);

			}
		}
		Set<Entry<Character, Integer>> entrySet = letterCount.entrySet();
		entrySet.stream().forEach(System.out::println);
		System.out.println("============================");

		// using java 8
		Map<Character, Long> countLetter = str.chars().filter(c -> c != ' ')
				.mapToObj(c -> (char) c).filter(Character::isLetter)
				.map(Character::toLowerCase).collect(Collectors.groupingBy(
						Function.identity(), Collectors.counting()));

		countLetter
				.forEach((key, value) -> System.out.println(key + ":" + value));

		// Duplicate words in a String
		String[] inputArr = str.split(" ");
		Map<String, Long> collect3 = Arrays.asList(inputArr).stream()
				.map(word -> word.toLowerCase()).collect(Collectors.groupingBy(
						Function.identity(), Collectors.counting()));
		System.out.println(collect3);
		
	}

}
