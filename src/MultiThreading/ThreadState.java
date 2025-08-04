package MultiThreading;

public class ThreadState {

	public static void main(String[] args) throws InterruptedException {
		System.out.println(Thread.currentThread().getState());
		
		Thread1 th1 = new Thread1();
		
		

		Thread th = new Thread(th1);
		System.out.println(th.getState()); // NEW STATE
		
		th.start();
		System.out.println(th.getState()); // NEW RUNNABLE
		Thread.currentThread().sleep(100);
		System.out.println(th.getState()); // Timed wating
		
		th.join();
		System.out.println(th.getState()); // Terminated
		
		

	}
	
	
}

class Thread1 implements Runnable{
	
	public void run() {
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Thread.currentThread().getName();
	}
}
