package practices;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class CallableFutureEx {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		callableFutInvoke();
	}

	public static void callableFutInvoke() throws InterruptedException, ExecutionException {
		Callable<Integer> task = () -> {
			//TimeUnit.SECONDS.sleep(5);
			Thread.sleep(50);
			return 123;
		};

		ExecutorService executor = Executors.newFixedThreadPool(1);
		Future<Integer> future = executor.submit(task);
		
		System.out.println("Future Done ? "+ future.isDone());
		
		Integer result = future.get();
		
		System.out.println("Future Done ? "+ future.isDone());
		
		System.out.println("Result "+ result);
		executor.shutdown();
	}

}
