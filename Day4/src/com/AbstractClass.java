package com;
abstract class Employee{
	public abstract void calculatesalary();
	public void displayCompanyName(){
		System.out.println("The company name is Zoho");
		
	}
}
class PermanentEmployee extends Employee{
	 public void calculatesalary() {
		System.out.println("the calculate salary is 35000");
	}
}
class ContractEmployee extends Employee{
	public void calculatesalary() {
		System.out.println("the calculate salary is 45000");
	}
}
public class AbstractClass {
	public static void main(String[]args) {
		PermanentEmployee pe1=new PermanentEmployee();
		ContractEmployee ce1=new ContractEmployee();
		pe1.calculatesalary();
		ce1.calculatesalary();
		Employee emp=new PermanentEmployee();
		emp.displayCompanyName();
		pe1.displayCompanyName();
		
	}
	
	
}

