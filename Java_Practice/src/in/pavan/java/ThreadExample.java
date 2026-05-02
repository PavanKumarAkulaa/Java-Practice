package in.pavan.java;

class Test extends Thread{
	
	public void run() {
		for(int i =1;i<=10;i++) {
			System.out.println("user thread = " +i);
		}
		}
	}

public class ThreadExample{
	public static void main(String[] args) {
		Test t = new Test();
		Thread t1 = new Thread(t);
		t1.start();
		
	}

}
