package com;
import java. util.Scanner;
public class ExceptionExample{
	public static void main(String[]main) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first number:");
		int num1=sc.nextInt();
		System.out.println("Enter the second number:");
		int num2=sc.nextInt();
		try {
			int div=num1/num2;
			System.out.println("the division answer is"+" "+div);
		}
		catch(ArithmeticException e) {
			System.out.println("cannot divide by zero");
		}
		finally {
			System.out.println("program finished");
		}
	}
}
