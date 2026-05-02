package in.pavan.java;

class ShowRoom{
	int value;
	boolean flag = true;
	
	public synchronized void produce(int i) {
		if(flag==true) {
			value=i;
			System.out.println("Produced value :" + i);
			notify();
			flag=false;
		}
		try {
			wait();
		} catch (InterruptedException ie) {
			ie.printStackTrace();
		}

	}
	
	public synchronized int consume() {
		if(flag==true) {
			try {
				wait();
			} catch (InterruptedException ie) {
				ie.printStackTrace();
			}
		}
		notify();
		flag=true;
		return value;
	}
}

class Producer extends Thread{
	ShowRoom s;
	
	public Producer(ShowRoom s) {
		this.s =s;
	}
	@Override
	public void run() {
		int count =1;
		while(true) {
			s.produce(count);
			count++;
			try {
				Thread.sleep(2000);
			} catch (InterruptedException ae) {
			System.out.println(ae);
			}
		}
	}
}

class Consumer extends Thread{
	ShowRoom s;
	 Consumer(ShowRoom s) {
		this.s= s;
	}
	 @Override
	public void run() {
		while(true) {
			int x = s.consume();
			System.out.println("Consumed value : "+x);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				System.out.println(e);
			}
		}
	}
}
public class InterThreadCommunication {
	public static void main(String[] args) {
		ShowRoom sh = new ShowRoom();
		Producer p = new Producer(sh);
		Consumer c = new Consumer(sh);
		Thread t1 = new Thread(p);
		Thread t2 = new Thread(c);
		t1.start();
		t2.start();
	}

}
