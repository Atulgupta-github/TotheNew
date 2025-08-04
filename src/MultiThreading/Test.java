package MultiThreading;

public class Test {

	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread().getName());/// main thread
		WorldByThreadClass wt = new WorldByThreadClass(); // NEW STATE
		wt.start();  // RUNNABLE
		
		WorldByRunableInterface wi = new WorldByRunableInterface();
		Thread th = new Thread(wi);
		th.start();
		
		
		for(;;) {
			System.out.println("Hello");
		}
		
		
		
		
		
		
		

	}

}
