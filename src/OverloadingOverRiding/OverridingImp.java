package OverloadingOverRiding;

public class OverridingImp {

	public static void main(String[] args) {
		
		
		EmployeeDTO w = new WebDeveloper();
		
		w.display1();
		w.displaye2();// static method return parent object
		
		// priavte and static method can not be override 
		

	}

}
