package DesignPattern.singleton;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;

public class SingletonDesingPattern {

	public static void main(String args[]) throws FileNotFoundException, IOException, ClassNotFoundException {
		
		
		Car c =Car.getCar();
		Car c1 =Car.getCar();
		System.out.println(c.hashCode());
		System.out.println(c1.hashCode());
		
		ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("abc.txt"));
		oos.writeObject(c);
		
		ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.txt"));
		Car c2= (Car) ois.readObject();
		
		System.out.println(c2.hashCode());
		
		
		Bike b1 = Bike.getBike();
		Bike b2 = Bike.getBike();
		System.out.println(b2.hashCode());
		System.out.println(b1.hashCode());
		
		
	}
}


class Bike {
	private static Bike bike;
	
	private Bike() {
		
	}
	
	public static Bike getBike() {
		if(bike == null) {
			synchronized (Bike.class) {
				if(bike== null) {
					bike = new Bike();
				}
			}
		}
		
		return bike;
	}
}
