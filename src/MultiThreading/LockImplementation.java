package MultiThreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockImplementation {
	public static void main(String [] args) {
		LockImplementation l = new LockImplementation();
		l.outerMethod();
	}

	private final Lock  lock =new ReentrantLock();
	public void outerMethod() {
		lock.lock();
		try {
			
			System.out.println("print outer method");
			innerMethod();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			lock.unlock();
		}
		
	}
	
	public void innerMethod() {
		lock.lock();
		try {
			System.out.println("print inner method");
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			lock.unlock();
		}
		
	}
}
