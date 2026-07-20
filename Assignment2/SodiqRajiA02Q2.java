/*COMP 1010 SECTION [A03]
* INSTRUCTOR: [Mr Stewart Wilcox]
* STUDENT NUMBER: [Student 7969479]
* ASSIGNMENT: [Assignment 2]
* QUESTION: [Question 2]
* PURPOSE: [To calculate monthly payment for mortgage and total amount paid when the contract ends]
*/

import java.util.Scanner;

public class SodiqRajiA02Q2 {
    static final int YEAR_TO_MONTH = 12; // 1 year = 12 months
    static final int FIXED_NUM = 1; // part of the formular given to calculate monthly payment
    static final int PERCENTAGE = 100; // this represent the %

    public static void main(String[] args) {
        // declaring and initializing my variables for the test method
        double amount1 = 100500.50;
        double amount2 = 200000000.00;
        double rate1 = 1.567;
        double rate2 = 10.5;
        int year1 = 1;
        int year2 = 25;

        // Getting information from my keyboard
        Scanner keyIn = new Scanner(System.in);
        System.out.print("Enter the loan amount: ");
        double loanAmount = keyIn.nextDouble();
        System.out.print("Enter the interest rate: ");
        double interestRate = keyIn.nextDouble();
        System.out.print("Enter the loan period in years: ");
        int period = keyIn.nextInt();

        // calling my print method
        printMortgageSummary(loanAmount, interestRate, period);

        // calling my test suite method

        /*
         * testSuite(amount1, rate1, year1);
         * testSuite(amount2, rate2, year2);
         */

        keyIn.close();
    }

    /*
     * Purpose: [This calculate the amount of monthly payment for mortgage]
     * Parameters:[double amount - Value borrowed to buy the property,
     * double interest - Rate applied to the principal on a yearly basis,
     * int time- How many years will be used to pay off the loan]
     * Return: [double - the monthly payment for mortgage]
     * Global used:[ YEAR_TO_MONTH, PERCENTAGE, FIXED_NUM]
     */
    static double calculateMortgage(double amount, double interest, int time) {

        double interestRate = interest / PERCENTAGE; // this gives me the rate in percentage
        double ratePerMonth = interestRate / YEAR_TO_MONTH; // this gives monthly rate
        double month = time * YEAR_TO_MONTH; // converting years inputed by the user to months

        // this return the monthly payment on mortgage
        return (amount * ratePerMonth) / (FIXED_NUM - (Math.pow(FIXED_NUM + ratePerMonth, -month)));
    }

    /*
     * Purpose: [This calculate the total payment made for the nortgage]
     * Parameters:[double amount - Value borrowed to buy the property,
     * double interest - Rate applied to the principal on a yearly basis,
     * int time- How many years will be used to pay off the loan]
     * Return: [double- it returns the vtotal payment made on mortgage]
     * Global used:[ the user will expect that no globals are accessed.]
     */
    static double totalPayment(double amount, double interest, int time) {
        int totalMonth = time * YEAR_TO_MONTH; // years inputed by the user in months
        // total payment for mortgage
        return calculateMortgage(amount, interest, time) * totalMonth;

    }

    /*
     * Purpose: [This calculate the total interest]
     * Parameters:[double amount - Value borrowed to buy the property,
     * double interest - Rate applied to the principal on a yearly basis,
     * int time- How many years will be used to pay off the loan]
     * Return: [double- it returns the interest paid on mortgage]
     * Global used:[ the user will expect that no globals are accessed.]
     */
    static double totalInterest(double amount, double interest, int time) {
        // total interest paid for mortgage
        return totalPayment(amount, interest, time) - amount;
    }

    /*
     * Purpose: [printing out all of my outputs ]
     * Parameters:[double amount - Value borrowed to buy the property,
     * double interest - Rate applied to the principal on a yearly basis,
     * int time- How many years will be used to pay off the loan]
     * Return: [It is returning nothing]
     * Global used:[YEAR_TO_MONTH]
     */
    static void printMortgageSummary(double amount, double interest, int time) {
        // Printing out inputs from keyboard
        System.out.println("\n\t\tHere is a summary of your loan based on the data provided:");
        System.out.printf("\nLoan Amount: %.2f", amount);
        System.out.println("\nEnter the interest rate: " + interest + "%");
        System.out.println("Enter the loan period in years: " + time + " years");

        // printing out my Results
        System.out.println("\n\t\tResults for your Loan Simulation:");
        System.out.printf("\nMonthly payment: %.2f", calculateMortgage(amount, interest, time));
        System.out.printf("\nTotal payment: %.2f", totalPayment(amount, interest, time));
        System.out.printf("\nTotal interest: %.2f", totalInterest(amount, interest, time));
        System.out.println("\n\tThank you for using the Mortgage Calculator!");
        System.out.println("\nThe program terminated normally.");
    }

    /*
     * Purpose: [Testing my calculate mortgage method]
     * Parameters:[double amount - Value borrowed to buy the property,
     * double interest - Rate applied to the principal on a yearly basis,
     * int time- How many years will be used to pay off the loan]
     * Return: [It is returning nothing]
     * Global used:[ the user will expect that no globals are accessed.]
     */
    static void testSuite(double num, double numNum, int year) {
        // Assigning the calculateMortgage method to a variable
        double monthlyPayment = calculateMortgage(num, numNum, year);

        // printing out my output
        System.out.println("\n\n\tTest Result: ");
        System.out.printf("\nMonthly payment: %.2f", monthlyPayment);

    }
}
