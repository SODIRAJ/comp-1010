import java.util.Scanner;
/*
* COMP 1010 SECTION [A03]
* INSTRUCTOR: [Mr. Stewart Wilcox]
* STUDENT NUMBER: [ 7969479]
* ASSIGNMENT: [Assignment 1]
* QUESTION: [Question 2]
*
* PURPOSE: [Modify the Question 1 program so that I can ask the user  to input some information asked ]
*/

public class SodiqRajiA1Q2 {
    public static void main(String[] args) {
        // https://www.webmd.com/diet/healthtool-food-calorie-counter

        Scanner scnr = new Scanner(System.in);

        final int carrot = 30; // calories per carrot
        final int weightX1 = 130; // 1st weight
        final int weightX2 = 155; // 2st weight
        final int caloriesY1 = 207; // 1st calories
        final int caloriesY2 = 246; // 2nd calories
        final double kgToPounds = 2.2046; // 1kg = 2.2046lbs
        final int kmToMeter = 1000; // 1km is equivalent to 1000m
        final int hrToMinutes = 60; // 1 hr = 60 minutes
        final double walkingSpeed = 3.0; // walking speed given in the question
        final double milesToKm = 1.61; // 1mile = 1.609344km
        final int meterToCenti = 100; // 1m = 100centimeter

        // Getting the number of carrots consumed in pounds from keyboard
        System.out.print("How many apples did you eat?");
        int numEaten = scnr.nextInt(); // amount taken
        int totalCalories = carrot * numEaten; // total calories consumed

        // calculation of slope
        double slope = (caloriesY2 - caloriesY1) / (weightX2 - weightX1);

        // Calculation of y intercept
        double yIntercept = caloriesY1 - (slope * weightX1);

        // Getting the Weight in pounds from keyboard
        System.out.print("How much do you weigh, in kg?");
        int userWeight = scnr.nextInt();
        double weightInPounds = kgToPounds * userWeight;

        // Calorie burn rate/ hour for the user
        double burnRatePerHour = slope * weightInPounds + yIntercept;

        // Calorie burn rate/minute
        double burnRatePerMin = burnRatePerHour / hrToMinutes;

        // Minutes they could walk based on energy consumption
        double walkConsumption = totalCalories / burnRatePerMin;

        double walkConsumptionPerHour = walkConsumption / hrToMinutes; // walk consumption per hour
        double speedWalk = milesToKm * walkingSpeed; // converting the walking speed from miles to km

        // Calculation of how far the user could walk
        double distance = walkConsumptionPerHour * speedWalk;

        // getting user height from keyboard
        System.out.print("How tall are you, in cm?");
        int userHeight = scnr.nextInt();

        // calculating the stride length
        double strideLength = userHeight * 0.43;

        // converting from centimeter to meters
        double strideLengthM = strideLength / meterToCenti;

        // calculation of steps
        double distanceM = distance * kmToMeter; // converted distance from Km to Meter
        double steps = distanceM / strideLengthM;

        // Getting the diameter of the track from the keyboard
        System.out.print("What is the track diameter, in meters?");
        int diameter = scnr.nextInt();

        // formular for circumference of a circle is pi* diameter
        double track = Math.PI * diameter; // This gives me the total size of the track

        // the lap Calculation
        double lap = distanceM / track;

        // printing the total calories
        System.out.println(numEaten + " Carrots contain a total of " + totalCalories + " calories.");

        // Printing the user weight
        System.out.print("You are " + userWeight + " Kilograms or ");
        System.out.printf(" %.2f pounds.", weightInPounds);

        // Printing the user burn rate per minute
        System.out.print("\nWhen walking, you consume ");
        System.out.printf("%.2f calories per minute.", burnRatePerMin);

        // Printing the minutes used to walk
        System.out.printf("\nYou would be able to walk %.2f minutes", walkConsumption);
        System.out.print(" if you ate " + numEaten + " carrots.");

        // Printing how far the user can walk
        System.out.printf("\nYou will be able to walk %.2f Km.", distance);

        // Printing the user total steps
        System.out.printf("\nIn time you will take %.0f steps.", steps);

        // Printing the lap
        System.out.printf("\nYou will take %.2f laps around the track.", lap);

        System.out.println("\nProgram terminated normally.");
        scnr.close();
    }
}
