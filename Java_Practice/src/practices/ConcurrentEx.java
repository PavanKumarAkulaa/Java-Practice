package practices;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConcurrentEx {
	public static void main(String[] args) {
		executorInvoke();
		executorServiceInvoke();
	}
	
	public static void executorInvoke() {
		Executor executor = new Caller();
		executor.execute(() -> {
			System.out.println("executor example");
			});
		
	}
	
	private static void executorServiceInvoke() {
		ExecutorService executorService = Executors.newFixedThreadPool(10);
		executorService.submit(() -> {
			System.out.println("executor service example");
			});
		//System.out.println(Thread.currentThread().getId());
		executorService.shutdown();
	}

}
