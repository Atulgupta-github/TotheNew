package DesignPattern.singleton;

import java.io.Serializable;

public class Car implements Serializable {
	
	private static Car car;
	
	
	private Car () {
		
	}
	
	
	public static Car getCar() {
		
		if(car==null) {
			car = new Car();
		}
		return car;
	}
	
	
	public Object readResolve() {
		return car;
	}
}
