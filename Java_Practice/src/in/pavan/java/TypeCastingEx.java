package in.pavan.java;

class ParentEx{
	void show() {
		System.out.println("Parent class show method");
	}
	
	void display() {
		System.out.println("Parent class display method");
	}
}

class ChildEx extends ParentEx{
	void show() {
		System.out.println("Child class show method");
	}
	
	void print() {
		System.out.println("Child class print method");
	}
	
	
}
public class TypeCastingEx {
	
	public static void main(String[] args) {
		
		
		/*
		 * ParentEx p = new ParentEx();
		 * p.show();
		 * p.display();
		 * 
		 * ChildEx c = new ChildEx();
		 * c.display();
		 * c.show();
		 * c.print();
		 */
		 
		
		
		/*
		 * ChildEx c = new ChildEx();
		 * 
		 * ParentEx pref = (ParentEx) c; //upcasting - child class obj referred
		 * to parent class ref
		 * pref.display();
		 * pref.show();
		 */
		  //pref.print();
		 
		
		ChildEx ch = new ChildEx();
		ParentEx preff = (ParentEx) ch;  //upcasting - child class obj is referred to parent class ref
		ChildEx cref = (ChildEx) preff; //downcasting - parent class obj is referred to child class ref
		cref.show();
		cref.display();
		cref.print();
		
		
		
	
		
	}

}
