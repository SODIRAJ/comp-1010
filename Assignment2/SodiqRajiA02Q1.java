/*COMP 1010 SECTION [A03]
* INSTRUCTOR: [Mr Stewart Wilcox]
* STUDENT NUMBER: [Student 7969479]
* ASSIGNMENT: [Assignment 2]
* QUESTION: [Question 1]
* PURPOSE: [A simple calculator that does addition, subtraction, multiplication and division]
*/

import java.util.Scanner;

public class SodiqRajiA02Q1 {
	public static void main(String[] args) {
		// declaring and initializing my variables for the test method
		double one = -5.5;
		double two = -10.0;
		double three = 0.0;
		double four = 3.0;

		// Getting the first and second number from keyboard
		Scanner keyIn = new Scanner(System.in);
		System.out.println("Enter the first number:");
		double firstNum = keyIn.nextDouble();
		System.out.println("Enter the second number:");
		double secondNum = keyIn.nextDouble();

		// calling the compute methods
		compute(firstNum, secondNum);

		// calling the test methods

		/*
		 * testSuite(one, two);
		 * testSuite(three, four);
		 */
		keyIn.close();
	}

	/*
	 * Purpose: [Calculate the sum of two numbers]
	 * Parameters:[double num1 - First number, double num2 - Second number]
	 * Return: [double - the sum of two numbers]
	 * Global used:[ the user will expect that no globals are accessed.]
	 */
	static double addition(double num1, double num2) {
		return num1 + num2; // this returns addition of two numbers
	}

	/*
	 * Purpose: [Calculate the difference of two numbers]
	 * Parameters:[double num1 - First number, double num2 - Second number]
	 * Return: [double - the difference of two numbers]
	 * Global used:[ the user will expect that no globals are accessed.]
	 */
	static double subtraction(double num1, double num2) {
		return num1 - num2; // this returns difference of two numbers
	}

	/*
	 * Purpose: [Do the multiplication of two numbers]
	 * Parameters:[double num1 - First number, double num2 - Second number]
	 * Return: [double - the multiplication of two numbers]
	 * Global used:[ the user will expect that no globals are accessed.]
	 */
	static double multiplication(double num1, double num2) {
		return num1 * num2; // this returns multiplication of two numbers
	}

	/*
	 * Purpose: [Do the division of two numbers]
	 * Parameters:[double num1 - First number, double num2 - Second number]
	 * Return: [double - the division of two numbers]
	 * Global used:[ the user will expect that no globals are accessed.]
	 */
	static double division(double num1, double num2) {
		return num1 / num2; // this returns division of two numbers
	}

	/*
	 * Purpose: [Call my print method]
	 * Parameters:[double num1 - First number, double num2 - Second number]
	 * Return: [Nothing is returned]
	 * Global used:[ the user will expect that no globals are accessed.]
	 */

	static void compute(double num1, double num2) {

		printCalculation(num1, num2); // calling my print calculation method
	}

	/*
	 * Purpose: [Calling my addition, subtraction, division,multiplication method
	 * and also output my results]
	 * Parameters:[double num1 - First number, double num2 - Second number]
	 * Return: [Nothing is returned]
	 * Global used:[ the user will expect that no globals are accessed.]
	 */

	static void printCalculation(double num1, double num2) {
		// Assigning the methods to a variable
		double add = addition(num1, num2);
		double sub = subtraction(num1, num2);
		double mult = multiplication(num1, num2);
		double div = division(num1, num2);

		// printing out my outputs
		System.out.printf("Addition: %.2f", add);
		System.out.printf("\nSubtraction: %.2f", sub);
		System.out.printf("\nMultiplication: %.2f", mult);
		System.out.printf("\nDivision: %.2f", div);
		System.out.println("\nThe program terminated normally.");
	}

	/*
	 * Purpose: [This test my addition, subtraction, division,multiplication methods
	 * and also output my results]
	 * Parameters:[double num1 - First number, double num2 - Second number]
	 * Return: [Nothing is returned]
	 * Global used:[ the user will expect that no globals are accessed.]
	 */

	static void testSuite(double num, double numNum) {
		System.out.println("\n\n Test results: ");
		// Calling my print method
		printCalculation(num, numNum);
	}
}
