package in.pavan.java;

class Colleges implements Runnable{
	int seats;
	public Colleges(int seats) {
		this.seats=seats;
	}
	@Override
	public synchronized void run() {
		Thread t = Thread.currentThread();
		String name = t.getName();
		System.out.println(name+ " no of seats before allotment : "+seats);
		if(seats >0) {
			try {
				Thread.sleep(2000);
				   System.out.println("seats alloted to : "+ name);
				   seats = seats-1;
			} catch (InterruptedException ie) {
				ie.printStackTrace();
			}
		}
		else {
			System.out.println("seat not alloted to :" + name);
		}
		System.out.println(name + " no of seats after allotment : "+ seats);
		System.out.println("======================================================");
		
	}
}

public class SynchronizeThread {
	public static void main(String[] args) {
		Colleges college = new Colleges(60); // single object multiple threads
		//College college2 = new College(50); multiple objects multiple threads
		Thread t1 = new Thread(college);
		Thread t2 = new Thread(college);
		Thread t3 = new Thread(college);
		Thread t4 = new Thread(college);
		Thread t5 = new Thread(college);
		Thread t6 = new Thread(college);
		t1.setName("Pavan");
		t2.setName("Kumar");
		t3.setName("Raju");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		t6.start();
		
		
		
	}

}
