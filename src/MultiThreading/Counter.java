package MultiThreading;

public class Counter {
	
	private int count =0;
	
	/*public synchronized int increament() {
		count++;
		return this.count;
	}*/
	
	public  int increament() {
		synchronized (Counter.class) {
			count++;
			return this.count;
		}
		
	}
	
	public int getCount() {
		return this.count;
	}
	
	public  int getCountSync() {
		return this.count;
	}

}
