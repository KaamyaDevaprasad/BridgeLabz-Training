package com.capgemini.training.practiceprograms;
import java.util.Scanner;
public class RectanglePerimeter {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the length: ");
		double length = sc.nextDouble();
		System.out.print("Enter the breadth: ");
		double breadth = sc.nextDouble();
		double perimeter = 2 * (length + breadth);
		System.out.println("Perimeter of the rectangle: " + perimeter);
		sc.close();
	}
}