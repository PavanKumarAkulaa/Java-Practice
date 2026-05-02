
package in.pavan.java;

public class StaticExample {
	
	int a =10;
	static int b = 20;
	
	//instance method
	void m1() {
		System.out.println("Instance method m1");
	}
	
	//static method
	static void m3() {
		System.out.println("Static method m3");
	}
	
	//instance method2
	void m2() {
		System.out.println("a :: " + a);
		m1();
		
		System.out.println("b :: " + b);
		m3();
	}
	
	static void m4() {
		System.out.println("b :: " +b);
		m3();
	}
	
	
	
	
	public static void main(String[] args) {
		
		System.out.println(b);
		m3();
		m4();
		
		
		StaticExample sExample = new StaticExample();
		System.out.println(sExample.a);
		sExample.m2();
	}

}
