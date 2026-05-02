package practices;

public class StringEx3 {
	public static void main(String[] args) {
		
		String s1= "Hello";
		String s2= "Hello";
		String s3= new String("Hello");
		String s4 = new String("Hello");
		System.out.println(s1.equals(s2));
		System.out.println(s1 == s3);
		System.out.println(s1 == s2);

		System.out.println(s1.hashCode() == s2.hashCode());
		System.out.println(s1.equals(s3));
		System.out.println(s4.hashCode() == s3.hashCode());
		System.out.println(s1.hashCode() +" " + s2.hashCode() + " " + s3.hashCode() + " "+s4.hashCode());
	}

}
