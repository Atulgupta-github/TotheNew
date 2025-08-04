package DesignPattern.factory;

public class Test {

	public static void main(String[] args) {
		Employee e = EmployeeFactory.getEmpl("java");
		e.getSalary();
		
		Employee e1 = EmployeeFactory.getEmpl("Web");
		e1.getSalary();

	}

}

interface Employee{
	void getSalary();
}

class JavaDev implements Employee{

	
	public void getSalary() {
		System.out.println("JAVA Dev ---50000");
		
	}
	
}

class WebDev implements Employee{
	
	public void getSalary() {
		System.out.println("Web Dev --- 300000");
	}
}

class EmployeeFactory {
	
	public static Employee  getEmpl(String value) {
		if(value.equals("Web")) {
			return new WebDev();
		}else if(value.equals("java")) {
			return new JavaDev();
		}else {
			return null;
		}
	}
	
}