package collections;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ArraysExample {
	
	public static void main(String[] args) {
		
		Integer[] arr = {22,44,1,3,76,87};
		System.out.println(Arrays.asList(arr));
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] + " ");
		}
		
		System.out.println();
		Arrays.sort(arr);
		
		for(Integer a:arr) {
			System.out.print(a + " ");
		}
		
		System.out.println();
		
		int intKey = 76;
		System.out.println("binarySearch :" + Arrays.binarySearch(arr, intKey));
		System.out.println("binarySearch :" + Arrays.binarySearch(arr,1,5, intKey));
		
		
	}

}
