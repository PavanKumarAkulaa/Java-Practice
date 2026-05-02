package practices;

import java.util.Arrays;

public class DuplicateArray {
	
	public static void main(String[] args) {
		
		int arr[] = {1,2,4,1,3,4,5,4};
		Arrays.sort(arr);

		int j = 0;
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]!=arr[j]) {
				j++;
				arr[j]=arr[i];
			}
		}
		
		//removeDuplicates(arr);
		
		for(int i = 0;i<=j;i++) {
			System.out.println(arr[i] + " ");
		}
	}

	

}
