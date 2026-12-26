package com.capgemini.training.practiceprograms;
import java.util.Scanner;
public class SimpleInterest {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the principal amount: ");
		double principal = sc.nextDouble();
		System.out.print("Enter the rate of interest: ");
		double rate = sc.nextDouble();
		System.out.print("Enter the duration in years: ");
		double time = sc.nextDouble();
		double SI = (principal*rate*time)/100;
		System.out.println("Simple Interest: " + SI);
		sc.close();
	}
}