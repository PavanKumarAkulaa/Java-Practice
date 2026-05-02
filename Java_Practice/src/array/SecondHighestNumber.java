package array;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestNumber {
	
	public static void main(String[] args) {
		
		Integer arr[] = {22,2,899,5,339,7,13};
		
		Integer secondHighest = Arrays.stream(arr)
			  .distinct()
			  .sorted(Comparator.reverseOrder())
			  .skip(1)
			  .findFirst()
			  .get();
		System.out.println(secondHighest);
	}

}
