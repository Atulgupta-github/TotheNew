package OverloadingOverRiding;

public class MathOperation {
	
	
	public static void main(String [] args) {
		add(3, 4);
		
		MathOperation M = new MathOperation();
		System.out.println(M.add(3, 4, 5));
	}
	
	public static int add (int a, int b) {
		return a+b;
	}
	
	public int add (int a ,int b, int c) {
		return a+b+c;
	}

}
