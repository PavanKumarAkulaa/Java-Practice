package array;

import java.util.Scanner;

public class removeElement {
	
	
	public static void main(String[] args) {
		
		int arr[] = {2,5,6,23,45,55};
		
		
		//remove 6
		int remove_index = 2;
		
		for(int i = remove_index; i< arr.length-1;i++) {
			arr[i] = arr[i+1];
		}
		
		/*
		 * for(int e : arr) {
		 * System.out.println(e);
		 * }
		 */
		
		for(int i=0;i<arr.length-1;i++) {
			System.out.println(arr[i]);
		}
		
		/*
		 * for(int a : arr) {
		 * System.out.println(a);
		 * }
		 */
		
	}
		

}
