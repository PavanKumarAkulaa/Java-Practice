package practices;

import java.util.Iterator;

public class ReverseString {
	public static void main(String[] args) {
		String str ="Pavan";
		String rstr ="";
		char ch;
	
		for (int i = 0; i < str.length(); i++) {
			ch = str.charAt(i);
			rstr = ch + rstr;
			//rstr = str.charAt(i) + rstr;
		}
		System.out.println("Reverse String : " + rstr);
		
		if (str.toLowerCase().equals(rstr.toLowerCase())) {
			System.out.println("String is Palindrome");
		}
		else {
			System.out.println("String is  not Palindrome");
		}
	}
}