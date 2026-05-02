package in.pavan.java.inheritanceexample;

public class Parent {
	public static void show() {
		System.out.println("Parent show() static method");
	}
	
	public void print() {
		System.out.println("Parent print() instance method");
	}
	
	public void welcome() {
		System.out.println("Parent welcome() instance method");
	}
	
	
	private void foo() {
		System.out.println("Parent foo() public method");
	}
	public static void test() {
		System.out.println("Parent test() static method");
	}
	
	private void hey() {
		System.out.println("private test");
	}
	
	protected void hi() {
		System.out.println("protected test");
	}

}
