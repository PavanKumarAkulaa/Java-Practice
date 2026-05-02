package in.pavan.java;

public class TryCatchEx {
	public static void main(String[] args) {
		System.out.println(("main"));
		try {
			int a = 10;
			int b = 20;
			int c= b/a;
			System.out.println(c);
			System.exit(0);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			System.out.println("Finally block");
		}
	}

}
