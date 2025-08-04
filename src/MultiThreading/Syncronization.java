package MultiThreading;

public class Syncronization {

	public static void main(String[] args) {
		Counter c= new Counter();
		
		MyThread m1 = new MyThread(c);
		MyThread m2 = new MyThread(c);
		
		m1.start();
		m2.start();
		
		try {
			m1.join();
			m2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println(c.getCount());

	}

}

class MyThread extends Thread{
	private Counter counter;
	
	public MyThread(Counter counter) {
		this.counter=counter;
		
	}
	
	public void run() {
		
		for(int i=0;i<1000;i++) {
			counter.increament();
		}
	}
}