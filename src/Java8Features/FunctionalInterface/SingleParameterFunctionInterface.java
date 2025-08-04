package Java8Features.FunctionalInterface;

public class SingleParameterFunctionInterface {

	public static void main(String[] args) {
		
		Square s =(int a)->{
			return a*a;
		};
		
		System.out.println(s.printSquare(4));
		
		s.qube(21);//default method
		
		Qube q = (int a)->{
			return a*a*a;
		};
		
		System.out.println(q.qube(4));
		
		Table t = new Table();
		t.printTable(10);
		
		HomeImp h = new HomeImp ();
		h.printhome();
		Home.Bike(); // Call static method using interface name
		
		Home h1 =(int a)->{
			return a;
		};
		
		h1.getFactorial(1);
		h1.printhome();
		
		

	}

}

interface Square{
	int printSquare(int a);
	
	default int qube(int d) {
		
		return d*d*d;
		/// in the fuctional interface have only one abstract method but it can have the multiple default and static method
	}
}

interface Qube{
	int qube(int a);
}

interface getTable{
	void printTable(int a);
}

interface Home{
	int getFactorial(int a);
	
	default void printhome() {
		System.out.println("home");
	}
	
	static void Bike() {
		System.out.println("bike");
	}
}


class Table implements getTable{
	
	
	public void printTable(int a) {
		for(int i=1;i<=10;i++) {
			System.out.println(a*i);
		}
	}
}




class HomeImp implements Home{

	@Override
	public int getFactorial(int a) {
		// TODO Auto-generated method stub
		return 0;
	}
	
}
