package in.pavan.java;

import java.util.Iterator;

public class MethodsThreads extends Thread{
	
	static int total =0;
	
	@Override
	public synchronized void run() {
		Thread currentThread = Thread.currentThread();
		System.out.println(currentThread.isDaemon());
		System.out.println(currentThread);
		
		System.out.println("user thread started calculation ");
		for(int i=1;i<=10;i++) {
			total = total+i;
		}
		System.out.println("user thread sending notification");
		notify();
		System.out.println("user total : "+total);
	}
	
	public static void main(String[] args) throws InterruptedException {
		Thread tsThread =Thread.currentThread();
		System.out.println(tsThread);
		System.out.println(tsThread.isDaemon());
		
		MethodsThreads mt = new MethodsThreads();
		
		Thread thread = new Thread(mt);
		System.out.println("main thread calling user thread");
		thread.start();
		
		synchronized (mt) {
			mt.wait(); // wait() is used to suspend the execution of thread until it receives notification for user thread, once
						// it receives notification then it excutes remaining below lines
			
		}
		System.out.println("main thread got notification");
		System.out.println("main total : "+mt.total);

	}

}
