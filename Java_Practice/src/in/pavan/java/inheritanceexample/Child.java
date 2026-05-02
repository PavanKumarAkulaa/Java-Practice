package in.pavan.java.inheritanceexample;

public class Child extends Parent {
	public static void show() {
		System.out.println("Child show() static method");
	}

	public void print() {
		test();
		System.out.println("Child print() instance method");
	}

	
	private void foo() {
		System.out.println("Child foo() private method");
	}
	
	@Override
	public void welcome() {
		System.out.println("Child welcome()");
	}
	

	
	@Override
	protected void hi() {
		// TODO Auto-generated method stub
		super.hi();
	}

}
