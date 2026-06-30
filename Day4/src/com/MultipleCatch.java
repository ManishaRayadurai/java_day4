package com;
import java.util.Scanner;
import java.util.InputMismatchException;
public class MultipleCatch {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		int arr[]= {10,20,30,40,50};
		try {
			int index=sc.nextInt();
			System.out.println(arr[index]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid array index");
			}
		catch(InputMismatchException e) {
			System.out.println("Give valid input");
		}
		finally {
			System.out.println("programm successfully run");
		}
	}
}
