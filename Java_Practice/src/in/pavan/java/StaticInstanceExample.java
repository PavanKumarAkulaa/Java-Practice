package in.pavan.java;

import java.io.PrintStream;

public class StaticInstanceExample {
	
	static {
		System.out.println("static 1");
	}
	 {
		System.out.println("instance 1");
	}
	 public StaticInstanceExample() {
		System.out.println("Zero con");
	}
	 public StaticInstanceExample(int x) {
			System.out.println("para con");
		}
	 
	 public static void test1() {
		 System.out.println("Static method 1");
	 }
	 
	 public void test2() {
		 System.out.println("Instance method 1");
	 }
	 
	 
	 public static void main(String[] args) {
		System.out.println("main");
		
		StaticInstanceExample s1 = new StaticInstanceExample();
		StaticInstanceExample s2 = new StaticInstanceExample(6);
		
		StaticInstanceExample.test1();
		s1.test2();
		
	}
	 static {
			System.out.println("static 2");
		}
		 {
			System.out.println("instance 2");
		}
	 
	 

}
