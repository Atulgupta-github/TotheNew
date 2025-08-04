package MultiThreading.explicitlock;

public class Main {

	public static void main(String[] args) {
		BankAccount bank = new BankAccount();
		Runnable task = new Runnable() {
			
			@Override
			public void run() {
				bank.withdraw(50);
				
			}
		};
		
		Thread th1 = new Thread(task,"Thread-1");
		Thread th2 = new Thread(task,"Thread-2");
		Thread th3 = new Thread(task,"Thread-3");
		th1.start();
		th2.start();
		th3.start();
		
		

	}

}

class BankAccount{
	private int balance =100;
	
	
	public synchronized void withdraw(int amount) {
		System.out.println(Thread.currentThread().getName()+"  attamting to withdraw .."+amount);
		if(amount<=balance) {
			System.out.println(Thread.currentThread().getName()+"  proceeding to withdraw ..");
			try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			balance =balance-amount;
			
			System.out.println(Thread.currentThread().getName()+"  complete to withdraw .. remaing balance "+balance);
			
					
		}else {
			System.out.println(Thread.currentThread().getName()+"  insufficient balance ..");
		}
	}
}