package com.capgemini.training.programmingelement.level1;
public class AgeOfHarry {
	public static void main(String[] args){
		//Assuming Harry's birth year is 2000 as mentioned in the question
		int birthYear = 2000;
		
		//Assuming current year as given in the question
		int currentYear = 2024;
		
		//Calculating Harry's age
		int harryAge = currentYear - birthYear;
		
		//Printing the result
		System.out.println("Harry's age in " + currentYear + " is " + harryAge);
	}
}