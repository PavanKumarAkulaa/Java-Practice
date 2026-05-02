package in.pavan.java.inheritanceexample;

public class Dog extends Animal{
	
	String dg = "Dog";
	
	public void bark() {
		System.out.println("Dog is barking.....");
	}

	@Override
	public void eat() {
		System.out.println("Eating chicken.....");
		super.eat(); //super- it is used to call the method of parent class
	}
	
	/*
	 * public void sleep() {
	 * System.out.println("hahahha");
	 * }
	 */
	
	

}
