package com;
abstract class Vehicle{
	 public abstract void Start();
	 public void displayVehicleType() {
		System.out.println("The are several types available");
	}
}
class Bike extends Vehicle{
	 public void Start() {
		System.out.println("Scooty");
	}
}
class Car extends Vehicle{
	 public void Start() {
		System.out.println("Maruti");
	}
}
public class AbstractVehicle {
	public static void main(String[]args) {
		 Vehicle v1=new Bike();
		 Vehicle v2=new Car();
		 v1.displayVehicleType();
		 v1.Start();
		 v2.Start();
		 
		
	}
}
