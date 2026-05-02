package practices;

public class StaticEx {
	
	int x;
	static int y;
	public static void main(String[] args) {
		
		StaticEx s1= new StaticEx();
		s1.x++;
		s1.y++;
		System.out.println(s1.x+ ":"+s1.y);
		
		StaticEx s2= new StaticEx();
		s2.x++;
		s2.y++;
		System.out.println(s2.x+ ":"+s2.y);
		
		StaticEx s3= new StaticEx();
		s3.x++;
		s3.y++;
		System.out.println(s3.x+ ":"+s3.y);
	}

}
