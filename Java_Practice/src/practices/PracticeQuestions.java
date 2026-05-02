package practices;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PracticeQuestions {

	public static void main(String[] args) {

		// 1. find the smallest missing number

		int arr[] = {2, 4, 6, 1, 3, 8};
		Arrays.sort(arr); // sorted the array {1,2,3,4,6,8} // result = 5
		int res = 1;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == res) {
				res++;
			} else {
				System.out.println(res);
				break;
			}
		}
		
		List<Integer> list = Arrays.asList(2, 4,2, 6, 1,4,5, 8,9);
		Set<Integer> numberSet = new HashSet<>(list);
		int missingNum = IntStream.iterate(1, i -> i + 1)
				.filter(i -> !numberSet.contains(i))
				.findFirst().orElse(1);
		System.out.println(missingNum);
		
		
		/*
		 * Arrays.sort(arr);
		 * OptionalInt findFirst = Arrays.stream(arr).distinct().sorted()
		 * .filter(i -> i >=0).filter(i -> i != Arrays.binarySearch(arr, i))
		 * .findFirst();
		 * 
		 * System.out.println(findFirst);
		 */
	}

}
