/*COMP 1010 SECTION [A03]
* INSTRUCTOR: [Mr Stewart Wilcox]
* STUDENT NUMBER: [Student 7969479]
* ASSIGNMENT: [Assignment 2]
* QUESTION: [Question 3]
* PURPOSE: [Calculate compound interest calculator and enhance  it to factor in the impact of inflation]
*/

import java.util.Scanner;

public class SodiqRajiA02Q3 {
    static final int FIXED_NUM = 1; // number given to us in the formular
    static final int PERCENTAGE = 100; // this represents the % used for rate

    public static void main(String[] args) {
        // declaring and initializing variable for my test suite method
        double amount1 = 50000000000.00;
        double amount2 = 100000000.00;
        double rate1 = 20.5;
        double rate2 = 10.5;
        int year1 = 80;
        int year2 = 5;
        double inflaRate1 = 15.25;
        double inflaRate2 = 10.55;

        Scanner keyIn = new Scanner(System.in);
        // Getting inputs from keyboard
        System.out.print("Enter the initial investment amount: ");
        double investAmount = keyIn.nextDouble();
        System.out.print("Enter the annual interest rate: ");
        double interestRate = keyIn.nextDouble();
        System.out.print("Enter the number of years for the investment: ");
        int numYears = keyIn.nextInt();
        System.out.print("Enter the inflation rate: ");
        double inflationRate = keyIn.nextDouble();

        // calling my summary investment method
        summaryOfInvestment(investAmount, interestRate, numYears, inflationRate);

        // calling my test suite method

        testSuite(amount1, rate1, year1, inflaRate1);
        testSuite(amount2, rate2, year2, inflaRate2);

        keyIn.close();
    }

    /*
     * Purpose: [This calculate the compund interest on investment]
     * Parameters:[double amount - the initial investment amount,
     * double interest - annual interest rate applied to investment,
     * int time- the number of years for the investment]
     * Return: [double - the compound interest on investment]
     * Global used:[ PERCENTAGE, FIXED_NUM]
     */
    static double calculateCompoundInterest(double amount, double rate, int years) {
        // this returns the amount of investment
        return amount * (Math.pow(FIXED_NUM + rate / PERCENTAGE, years));
    }

    /*
     * Purpose: [This calculate the compund interest on investment after
     * adjusting the impact if inflation on purchasing power]
     * Parameters:[double amount - the initial investment amount,
     * double interest - annual interest rate applied to investment,
     * int time- the number of years for the investment,
     * double inflationRate - inflation rate ]
     * Return: [double - the compound interest on investment after adjusting
     * inflation]
     * Global used:[ PERCENTAGE, FIXED_NUM]
     */
    static double adjustForInflation(double amount, double rate, int years, double inflationRate) {
        // this returns the amount of investment adjusted for inflation
        return calculateCompoundInterest(amount, rate, years) * Math.pow(FIXED_NUM - inflationRate / PERCENTAGE, years);
    }

    /*
     * Purpose: [To calculate my interest gain]
     * Parameters:[double amount - the initial investment amount,
     * double interest - annual interest rate applied to investment,
     * int time-the number of years for the investment ]
     * Return: [double - the interest gained on investment]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static double interestGain(double amount, double rate, int years) {
        // calculating the interest gained on investment
        return calculateCompoundInterest(amount, rate, years) - amount;

    }

    /*
     * Purpose: [To calculate my inflation interest gain]
     * Parameters:[double amount - the initial investment amount,
     * double interest - annual interest rate applied to investment,
     * int time-the number of years for the investment
     * double inflationRate - inflation rate ]
     * Return: [double - the gain obtained on interest after computing inflation]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static double inflationInterestGain(double amount, double rate, int years, double rateOfInflation) {
        // calculating the interest gained after considering inflation
        return adjustForInflation(amount, rate, years, rateOfInflation) - amount;
    }

    /*
     * Purpose: [ printing out all my outputs ]
     * Parameters:[double amount - the initial investment amount,
     * double interest - annual interest rate applied to investment,
     * int time-the number of years for the investment,
     * double rateOfInflation - inflation rate]
     * Return: [It is returning nothing]
     * Global used:[the user will expect that no globals are accessed.]
     */

    static void summaryOfInvestment(double amount, double rate, int years, double rateOfInflation) {
        // printing out input from keyboard
        System.out.println("\n\t\tSummary of your investment based on the data provided:");
        System.out.printf("\nInitial investment amount: %.2f", amount);
        System.out.printf("\nAnnual interest rate: %.2f", rate);
        System.out.print("%");
        System.out.println("\nNumber of years for the investment: " + years);

        // // printing out my investment amount and interest gain
        System.out.printf("Total gain from interest: %.2f", interestGain(amount, rate, years));
        System.out.printf("\nTotal gain after investment: %.2f",
                calculateCompoundInterest(amount, rate, years));

        // printing my inflation on investment output
        System.out.println("\n\n\t\tImpact of inflation on your investment:");
        System.out.printf("\nTotal gain from interest(adjusted for inflation): %.2f",
                inflationInterestGain(amount, rate, years, rateOfInflation));
        System.out.printf("\nTotal amount after investment (adjusted for inflation): %.2f",
                adjustForInflation(amount, rate, years, rateOfInflation));
        System.out.println("\nThe program terminated normally.");
    }

    /*
     * Purpose: [This test my calculateCompoundInterest method and
     * adjustForInflation method ]
     * Parameters:[double amount - the initial investment amount,
     * double interest - annual interest rate applied to investment,
     * int time-the number of years for the investment,
     * double rateOfInflation -inflation rate ]
     * Return: [It is returning nothing]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static void testSuite(double amount, double rate, int years, double rateOfInflation) {
        // printing out my test results
        System.out.println("\n\n\t\tTest Results:");
        System.out.printf("\n\nTest result for investmentGain: %.2f",
                calculateCompoundInterest(amount, rate, years));
        System.out.printf("\n\nTest result for inflation gain: %.2f",
                adjustForInflation(amount, rate, years, rateOfInflation));
    }
}