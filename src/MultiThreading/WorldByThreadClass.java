package MultiThreading;

public class WorldByThreadClass extends Thread {

	
	public void run() {
		for(;;) {
			System.out.println("World by class");
		}
	}
}
