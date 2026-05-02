package in.pavan.java;

public class StaticInstanceEx {

	static {
		System.out.println("static block 1");
	}

	{
		System.out.println("instance block 1");
	}
	
	public void test() {
		System.out.println("testing");
	}

	StaticInstanceEx() {
		System.out.println("sample zero constructor");
	}

	StaticInstanceEx(int x) {
		System.out.println("sample para constructor");
	}

	public static void main(String[] args) {
		System.out.println("main method calling");

		StaticInstanceEx s1 = new StaticInstanceEx();

		StaticInstanceEx s2 = new StaticInstanceEx(2);
		
		StaticInstanceEx s3 = new StaticInstanceEx();
	}

	{
		System.out.println("instance block 2");
	}
	static {
		System.out.println("static block 2");
	}

}
