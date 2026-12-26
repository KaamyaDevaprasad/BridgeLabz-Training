package com.capgemini.training.practiceprograms;
import java.util.Scanner;
public class CylinderVolume {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the radius: ");
		double radius = sc.nextDouble();
		System.out.print("Enter the height: ");
		double height = sc.nextDouble();
		double area = Math.PI * radius * radius * height;
		System.out.println("Area of the cylinder: " + area);
		sc.close();
	}
}