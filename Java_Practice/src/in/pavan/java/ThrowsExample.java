package in.pavan.java;

public class ThrowsExample {
	
	public static void main(String[] args) {
		System.out.println("main method");
		
		try {
			show();
		}
		catch (ArithmeticException e) {
			e.printStackTrace();
			System.out.println(e);
			System.out.println(e.toString());
		}
		System.out.println("main last line");
	
	}

	static void show() throws ArithmeticException{
		System.out.println("show method");
		System.out.println(6/0);
		System.out.println("Show last line");
	}
}
