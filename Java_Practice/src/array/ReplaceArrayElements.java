package array;

import java.util.Iterator;

public class ReplaceArrayElements {
	
	public static void main(String[] args) {
		int arr[] = {8,9,22,11,5,16,7,6};
		
		//output = {22,22,-1,16,16,-1,-1,-1}
		
		int size = arr.length;
		
		int maxFromRight = arr[size-1];
		
		arr[size-1] = -1; // anyway it is -1 beacuse no elements after that
		
		for(int i = size-2; i>=0;i--) {
			
			int temp = arr[i];
			
			if(maxFromRight > arr[i]) {
				arr[i] = maxFromRight;
			}else {
				arr[i] = -1;
			}
			
			if (maxFromRight < temp) {
				maxFromRight = temp;
				
			}
			
		}
		for(int i=0; i<size;i++) {
			System.out.println(arr[i]);
		}
	}

}
