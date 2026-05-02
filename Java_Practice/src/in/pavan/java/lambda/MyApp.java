package in.pavan.java.lambda;

public class MyApp{
	
	public static void main(String[] args) {
		
		//without lambda expression
		MyInterfac my = new MyInterfac() {
			
			@Override
			public String m2() {
				return "Hi";	
			}
		
		};
		System.out.println(my.m2());
		
		//with lambda expression
		MyInterfac mif = () -> {
			return "Hello...m2 method called";
		};
		System.out.println(mif.m2());
		
		
		
	}

}
