package in.pavan.java;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

import javax.xml.ws.WebFault;

public class MethodsExample {

	/*
	 * int rollNo = 20;
	 * String name = "Pavan";
	 * double marks = 25d;
	 */
	
	public static void main(String[] args) {
		System.out.println("Main Method");
		
		//display();
		
		
		 
		MethodsExample example = new MethodsExample();
		example.display();
		//example.main(args);
		 
		//MethodsExample.display();
	}
	
	public static void display() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter roll no ::");
		int rollNo = scanner.nextInt();
		
		System.out.println("Enter your name :: ");
		String name = scanner.next();
		
		System.out.println("Enter your marks");
		double marks = scanner.nextDouble();
		
		System.out.println("Roll no:: " + rollNo);
		System.out.println("Name :: " + name);
		System.out.println("Marks :: " + marks);
		
	}
	
	
	

}
