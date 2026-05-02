package in.pavan.java;

class College implements Runnable{
	int seats;
	public College(int seats) {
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
		System.out.println("==================================================");
		
	}
}

public class MultipleThread {
	public static void main(String[] args) {
		College college = new College(60); // single object multiple threads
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
		
		try {
			//System.out.println("The current thread name: "+Thread.currentThread().getName());
			t1.join();
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		
		t2.start();
		
		try {
			//System.out.println("The current thread name: "+Thread.currentThread().getName());
			t2.join();
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		
		t3.start();
		
		try {
			//System.out.println("The current thread name: "+Thread.currentThread().getName());
			t3.join();
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		
		t4.start();
		
		try {
			//System.out.println("The current thread name: "+Thread.currentThread().getName());
			t4.join();
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		
		t5.start();
		
		try {
			//System.out.println("The current thread name: "+Thread.currentThread().getName());
			t5.join();
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		
		t6.start();
		
	}

}
