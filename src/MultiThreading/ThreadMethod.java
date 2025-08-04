package MultiThreading;

public class ThreadMethod  {
	public static void main(String args []) {
		
		
		ThreadA a = new ThreadA();
		a.start();
		//a.interrupt();
		
		ThreadB b1 = new ThreadB();
		b1.start();
		ThreadB b2 = new ThreadB();
		b2.start();
		
		ThreadC c = new ThreadC();
		
		Thread tc1 = new Thread(c);
		//Thread tc2 = new Thread(c);// user thread
		tc1.setDaemon(true); // low priory thread jvm not wait 
		tc1.start();
		//tc2.start();
	}
}



class ThreadA extends Thread{
	
	public void run() {
		
		try {
			Thread.sleep(1000);
			System.out.println("hello");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}


class ThreadB extends Thread{
	
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Thread.."+ Thread.currentThread().getName() +" is running ");
			Thread.yield();///
		}
	}
}

class ThreadC implements Runnable{
	
	public void run() {
		while(true) {
			
			System.out.println(" Thread is running .....");
		}
	}
}

// method start, run ,interrupt, yield, 