package OverloadingOverRiding;

public class WebDeveloper extends EmployeeDTO {
	
	private void display() {
		System.out.println("private method");
	}
	public void display1() {
		System.out.println("webprivate method");
	}
	
	static void displaye2() {
		System.out.println("webstatic private method");
	}
	
	
	

}
