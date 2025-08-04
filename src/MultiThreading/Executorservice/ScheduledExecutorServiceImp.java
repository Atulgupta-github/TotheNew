package MultiThreading.Executorservice;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceImp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ScheduledExecutorService scheduler1 =Executors.newSingleThreadScheduledExecutor();
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
		scheduler.schedule(()->System.out.println("Task is executing after delay at 1 second"), 1, TimeUnit.SECONDS);
		
		
		
		 ScheduledFuture<?> future=  scheduler.scheduleAtFixedRate(()->System.out.println( "Task is executing after delay at 2 second AND RUN EVERY 4 SECOND"), 2, 4, TimeUnit.SECONDS);
		
		
		scheduler.schedule(()->{
			System.out.println("sheduler will shutdown after 20 second");
			scheduler.shutdown();
		}, 20, TimeUnit.SECONDS);
		//scheduler.shutdown();
	}

}
