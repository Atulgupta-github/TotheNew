package MultiThreading;

public class WorldByRunableInterface implements Runnable {
	
	public void run() {
		for(;;) {
			System.out.println("world by interface");
		}
	}

}
