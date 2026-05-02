package in.pavan.java;

import java.util.Scanner;

public class Palindrome {
	
	public static void main(String[] args) {
		
		//MADAM
		String str = "maDaMa";
		String reverseString ="";
		char c;
		//int length = str.length();
		//System.out.println(str.charAt(2));
		for(int i=0;i<str.length();i++) {
			reverseString=str.charAt(i) + reverseString;
		}
		System.out.println(reverseString);
		
		if(str.toLowerCase().equals(reverseString.toLowerCase())) {
			System.out.println(str  + " is palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
		
	}

}
