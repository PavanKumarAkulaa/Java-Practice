package in.pavan.java.inheritanceexample;


public class TestClass {
	public static void main(String[] args) {
		Parent p = new Child();
		p.show();
		p.print();
		
		Child child = new Child();
		child.show();
	}

}
