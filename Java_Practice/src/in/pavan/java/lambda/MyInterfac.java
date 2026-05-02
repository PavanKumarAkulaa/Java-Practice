package in.pavan.java.lambda;

@FunctionalInterface
public interface MyInterfac {
	
	public String m2();
	
	default public void m1() {
		System.out.println("hello");
	}

}

