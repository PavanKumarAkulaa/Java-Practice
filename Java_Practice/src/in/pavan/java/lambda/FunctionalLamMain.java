package in.pavan.java.lambda;

public class FunctionalLamMain {
	
	public static void main(String[] args) {
		
		//implementation for functional interface abstract method
		FunctionalLambdaEx fl = (String message) -> System.out.println("hello " + message);
		
		//calling funcation interface method
		fl.helloMessage("Pavan");
	}

}
