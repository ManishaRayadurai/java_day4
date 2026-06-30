package com;

public class WrapperMethods {
	public static void main(String[]args) {
		String age = "21"; 
		String mark = "89.5"; 
		int salary = 35000; 
		double percentage = 87.75; 
		char section = 'A';
	    int a=Integer.parseInt(age);
	    double b=Double.parseDouble(mark);
	    String c=Integer.toString(salary);
	    String d=Double.toString(percentage);
	    Integer e=100;
	    Integer f=200;
	    int compare=e.compareTo(f);
	    int max=Integer.max(e, f);
	    int min=Integer.min(e, f);
	    int changeto=e.intValue();
	    Double douabj=56.0;
	    double change=douabj.doubleValue();
        boolean isLetter = Character.isLetter(section);

        System.out.println("Age: " + a);
        System.out.println("Mark: " + b);
        System.out.println("Salary String: " + c);
        System.out.println("Percentage String: " +d);
        System.out.println("Compare Result: " + compare);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        System.out.println("Integer to int: " + changeto);
        System.out.println("Double to double: " + douabj);
        System.out.println("Section is Letter: " + isLetter);

	}
	
}

