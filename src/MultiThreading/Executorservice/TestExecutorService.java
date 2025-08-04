package MultiThreading.Executorservice;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestExecutorService {

	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(3);
		//ExecutorService singleexecutor = Executors.newSingleThreadExecutor();
		
		Runnable task1 = ()->{
			System.out.println(Thread.currentThread().getName()+" task1 execute start");
			print();
			System.out.println(Thread.currentThread().getName()+" task1 execute end");
		};
		
		Thread th = new Thread(task1);
		try {
			th.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Runnable task2 = ()->{
			
			System.out.println(Thread.currentThread().getName()+" task2 execute start");
			print();
			System.out.println(Thread.currentThread().getName()+" task2 execute end");
			
		};
		
		
		 Callable<String> task3 =()->{
			System.out.println(Thread.currentThread().getName()+" task3 execute start");
			print();
			System.out.println(Thread.currentThread().getName()+" task3 execute end");
			return "complete";
		};
		
		 Callable<String> task4 =()->{
				System.out.println(Thread.currentThread().getName()+" task3 execute start");
				print();
				System.out.println(Thread.currentThread().getName()+" task3 execute end");
				return "complete";
			};
		
		 executor.submit(task1);
		 Future<String> f=executor.submit(task2,"completee");
		 try {
			String foutput =f.get();
			f.isDone();
			f.cancel(true);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ExecutionException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		 Future<String> y=executor.submit(task3);
		List<Callable<String>> list= Arrays.asList(task3,task4);
		try {
			List<Future<String>>output = executor.invokeAll(list);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		executor.shutdown();
		
		
	}
	
	
	public static void print() {
		for(int i=1;i<11;i++) {
			System.out.println(i+"priint value by" +Thread.currentThread().getName());
		}
	}
	
	
	
	 

}
