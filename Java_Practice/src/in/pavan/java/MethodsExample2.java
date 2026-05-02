package in.pavan.java;

public class MethodsExample2 {
	
	public static void main(String[] args) {
		
		String msg = "Hey hello";
		
		MethodsExample2 mExample2 = new MethodsExample2();
		mExample2.display(msg);
				
		
	}
	
	
	
	public static void display(String message) {
		
		System.out.println("Parameter :: " + message);
		
	}

}
