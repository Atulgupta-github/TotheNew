package MultiThreading.Executorservice;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorProblemImp {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		
		/*ExecutorService executor= Executors.newFixedThreadPool(3);
		
		
		Future<String> future1=executor.submit(new DependentService());
		Future<String> future2=executor.submit(new DependentService());
		Future<String> future3=executor.submit(new DependentService());
		
		future1.get();
		future2.get();
		future3.get();
		
		System.out.println("all service is finished");
		executor.shutdown();*/
		
		
		//or this way
		
		
		// countdown latch is not a reuseble
		int numberOfService=3;
		ExecutorService executor= Executors.newFixedThreadPool(numberOfService);
		CountDownLatch latch = new CountDownLatch(numberOfService);
		
		executor.submit(new DependentService(latch));
		executor.submit(new DependentService(latch));
		executor.submit(new DependentService(latch));
		
		latch.await();
		

		System.out.println("all service is finished");
		executor.shutdown();
		

	}

}


class DependentService implements Callable<String>{

	private final CountDownLatch latch;
	
	public DependentService(CountDownLatch latch) {
		this.latch=latch;
	}
	
	@Override
	public String call() throws Exception {
		try{
			System.out.println("service is sraeted "+ Thread.currentThread().getName());
			Thread.sleep(2000);
		}finally {
			latch.countDown();
		}
		
		return "ok";
	}
	
}