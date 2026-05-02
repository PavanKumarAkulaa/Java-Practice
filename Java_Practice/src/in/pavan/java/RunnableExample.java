package in.pavan.java;

class Tests implements Runnable{
	
	@Override
	public void run() {
		for(int i =1;i<=10;i++) {
			System.out.println("user thread = " +i);
		}
		}
}

public class RunnableExample{
	public static void main(String[] args) {
		Tests t = new Tests();
		Thread th = new Thread(t);
		th.start();
	}

}
