package in.pavan.java;

import java.util.Iterator;
import java.util.Scanner;

public class prime {
	
	public static void main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter start number: ");
		int startNum = scanner.nextInt();
		
		System.out.println("Enter end number: ");
		int endtNum = scanner.nextInt();
		
		int num = 0;
		String primeNumbers = "";
		
		for(int n = startNum; n<=endtNum;n++) { //1 - 44
			
			int counter = 0;
			
			for(num=n ;num>=1;num--) {//1,2,3,4,5
				
				if(n%num ==0) {
					counter = counter + 1;
				}
			}
			
			if(counter==2) {
				primeNumbers = primeNumbers + n + " ";
			}
			
		}
		System.out.println("Prime numbers are  :: " + primeNumbers);
	}

}
