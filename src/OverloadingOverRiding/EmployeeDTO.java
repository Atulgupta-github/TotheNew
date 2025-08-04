package OverloadingOverRiding;

public class EmployeeDTO {
	
	private int age;
	private int salary;
	private String name;
	
	private static String company;
	
	private void display() {
		System.out.println("private method");
	}
	
	static void displaye2() {
		System.out.println("static private method");
	}
	public void display1() {
		System.out.println("private method");
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public static String getCompany() {
		return company;
	}
	public static void setCompany(String company) {
		EmployeeDTO.company = company;
	}
	
	
	

}
