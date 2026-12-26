package com.capgemini.training.practiceprograms;
import java.util.Scanner;
public class Addition{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the first number: ");
		int n1 = scanner.nextInt();
		System.out.print("Enter the second number: ");
		int n2 = scanner.nextInt();
		System.out.println("Sum:"+(n1+n2));
		scanner.close();
	}
}