package practices;

import java.util.Arrays;

public class NearestNumArray {
	
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,6,8,9,10};
		int targetNum = 5;
		
		Integer nearestNum = Arrays.stream(arr).boxed().min((a,b) -> Integer.compare(Math.abs(a - targetNum), Math.abs(b - targetNum)))
		.orElseThrow(() -> new IllegalArgumentException("Array is empty"));
		
		System.out.println("Nearest num :" + nearestNum);
	}

}
