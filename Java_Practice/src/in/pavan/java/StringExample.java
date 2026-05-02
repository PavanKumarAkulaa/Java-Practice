package in.pavan.java;

public class StringExample {
	
	public static void main(String[] args) {
		
		String str = "Pavan";
		//str = new String("Kumar");
		System.out.println(str);
		
		
		//String Buffer
		StringBuffer sBuffer = new StringBuffer("Hello");
		System.out.println(sBuffer);
		System.out.println(sBuffer.insert(4, "Kumar"));
		System.out.println(sBuffer.deleteCharAt(5));
		System.out.println(sBuffer.reverse());
		
		
		
		//String Builder
		
		StringBuilder stringBuilder = new StringBuilder("Kumar");
		System.out.println(stringBuilder);
		System.out.println(stringBuilder.deleteCharAt(3));
		System.out.println(stringBuilder);
		System.out.println(stringBuilder.insert(3, "Pavan"));
		System.out.println(stringBuilder);
		System.out.println(stringBuilder.reverse());
		System.out.println(stringBuilder);
	}

}
