package Java8Features.FunctionalInterface;

public class ZeroParameterFunctionInterface {

	public static void main(String [] args) {
		
		
		PrintInterface p =()->{
			System.out.println("print value");
		};
		
		p.print();
	}
	
	
}


interface PrintInterface{
	void print();
}