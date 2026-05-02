package in.pavan.java;

public class TryCatchExample {
	public static void main(String[] args) {
		System.out.println("line one");
		System.out.println(args.length);
		try {
			//String args1[] = new String[] {"35","10","23","44","55"};
			String s1 = args[0];
			String s2 = args[1];
			int a = Integer.parseInt(s1);
			
			int b = Integer.parseInt(s2);
			System.out.println(a/b);
		} catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
			e.printStackTrace();
		}
		
		finally {
			System.out.println("Special line");
		}
		
		System.out.println("line four");
	}

}
