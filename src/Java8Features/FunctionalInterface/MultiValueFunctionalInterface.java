package Java8Features.FunctionalInterface;

public class MultiValueFunctionalInterface {

	public static void main(String[] args) {
		
		
		PrintArea p = (int l ,int b)->{
			System.out.println(l*b);
		};
		
		p.getArea(2, 5);

	}

}

interface PrintArea{
	
	
	void getArea(int a, int b);
}