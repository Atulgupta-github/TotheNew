package Syncronization;

public class SynImplementation {

	public static void main(String args) {
		
		getTable();
		getTable1();
	}
	
	
	
	public synchronized static void   getTable() {
		int x=10;
		for(int i=1;i<11;i++) {
			System.out.println(x*i);
		}
	}
	
	
	public static void   getTable1() {
		int x=10;
		if(x!=0) {
			synchronized(SynImplementation.class) {
				for(int i=1;i<11;i++) {
					System.out.println(x*i);
				}
			}
		}
		
	}
}
