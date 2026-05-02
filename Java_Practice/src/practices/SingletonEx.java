package practices;



class Singleton{
	
	private static final Singleton instance = new Singleton();
	public String s;
	
	private Singleton() {
		s = "hello I am string part of Singleton class";
	}
	
	public static Singleton getInstance() {
		return instance;
	}
}
public class SingletonEx {
	public static void main(String[] args) {
		Singleton x = Singleton.getInstance();
		Singleton y = Singleton.getInstance();
		if (x == y) {
			System.out.println("Both are same");
		}
	}

}
