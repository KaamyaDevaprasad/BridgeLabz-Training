package com.capgemini.training.practiceprograms;
import java.util.Scanner;
public class AverageCalculation {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first number: ");
		double first = sc.nextDouble();
		System.out.print("Enter the second number: ");
		double second = sc.nextDouble();
		System.out.print("Enter the third number: ");
		double third = sc.nextDouble();
		double Average = (first + second + third)/3;
		System.out.println("Average of the 3 numbers: " + Average);
		sc.close();
	}
}