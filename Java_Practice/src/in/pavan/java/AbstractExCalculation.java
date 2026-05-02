package in.pavan.java;

abstract class Shape {
	
	int dim1, dim2;

	public Shape(int dim1, int dim2) {
		this.dim1 = dim1;
		this.dim2 = dim2;
	}
	
	abstract double area();

}

class Rectangle extends Shape{

	public Rectangle(int length, int breadth) {
		super(length, breadth);
		
	}

	@Override
	double area() {
		
		return dim1 * dim2;
	}
	
}

class Triangle extends Shape{

	public Triangle(int base, int height) {
		super(base, height);
	}

	@Override
	double area() {
		
		return 0.5 *dim1 * dim2;
	}
	
}

public class AbstractExCalculation{
	
	public static void main(String[] args) {
		Shape ac = new Rectangle(2, 5);
		double res = ac.area();
		System.out.println("Rectangle Area :  " + res);
		
		Shape ac1 = new Triangle(10, 20);
		double res1 = ac1.area();
		System.out.println("Triangle area : " + res1);
	}
}
