package in.pavan.java;

import java.util.Iterator;
import java.util.Scanner;

public class MultiArray {
	
	public static void main(String[] args) {
		
		System.out.println("Please enter 10 values : ");
		
		Scanner scanner = new Scanner(System.in);
		
		int arr[] = new int[10];
		
		/*
		 * for (int i = 0; i<arr.length; i++) {
		 * arr[i] = scanner.nextInt();
		 * //System.out.println(i);
		 * 
		 * }
		 * int sum = 0;
		 * for (int i : arr) {
		 * sum = sum + i;
		 * }
		 * System.out.println(sum);
		 */
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = scanner.nextInt(); 
		}
		
		int sum = 0;
		double average = 0d;
		for (int i : arr) {
			sum = sum + i;			
		}
		average = sum/arr.length;
		System.out.println("Average is :: " + average);
	}

}
