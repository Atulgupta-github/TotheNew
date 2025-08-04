package MultiThreading.Executorservice;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceMultiThreading {

	public static void main(String[] args) {
		System.out.println("multiThreding imp "+ Thread.currentThread().getName());
		ExecutorService exe = Executors.newSingleThreadExecutor();
		ExecutorService poolexe = Executors.newFixedThreadPool(10);
		
		Runnable task= ()->{
			System.out.println("multiThreding imp "+ Thread.currentThread().getName());
		};
		Runnable task1= ()->{
			System.out.println("1multiThreding imp "+ Thread.currentThread().getName());
		};
		Runnable task2= ()->{
			System.out.println("2multiThreding imp "+ Thread.currentThread().getName());
		};
		Callable<String> cTask = ()->{
			System.out.println("ctask imp "+ Thread.currentThread().getName());
			return"task compplete";
		};
		exe.submit(task);
		exe.shutdownNow();
		
		poolexe.submit(cTask);
		poolexe.submit(task1);
	}

}
