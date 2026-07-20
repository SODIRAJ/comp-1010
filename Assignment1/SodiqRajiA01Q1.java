/*
* COMP 1010 SECTION [A03]
* INSTRUCTOR: [Mr. Stewart Wilcox]
* STUDENT NUMBER: [ 7969479]
* ASSIGNMENT: [Assignment 1]
* QUESTION: [Question 1]
*
* PURPOSE: [calculating and Printing out the number of carrot and its total calories,
           the user's weight in kg and pounds, the total calories consumed per minute when walking,
            the minutes the user will walk for,the distance the user will walk,
            the steps the user will take,the laps the user will take around the track.]
*/

public class SodiqRajiA01Q1 {
    public static void main(String[] args) {
        // https://www.webmd.com/diet/healthtool-food-calorie-counter

        // Variables declaration and Instansiation
        final int carrot = 30; // calories per carrot
        int numEaten = 30; // amount taken
        int totalCalories = carrot * numEaten; // total calories consumed
        final int weightX1 = 130; // 1st weight
        final int weightX2 = 155; // 2nd weight
        final int caloriesY1 = 207; // 1st calories
        final int caloriesY2 = 246; // 2nd calories
        final int userWeight = 67; // user weight in kg
        final int userHeight = 178; // user height
        final int meterToCenti = 100; // 1m = 100centimeter
        final double kgToPounds = 2.2046; // 1kg = 2.2046lbs
        final double diameter = 200; // diameter of the track in meters
        final int kmToMeter = 1000; // 1km is equivalent to 1000m
        final int hrToMinutes = 60; // 1 hr = 60 minutes
        final double walkingSpeed = 3.0; // walking speed given in the question
        final double milesToKm = 1.61; // 1mile = 1.61km

        // calculation of slope
        double slope = (caloriesY2 - caloriesY1) / (weightX2 - weightX1);

        // Calculation of y intercept
        double yIntercept = caloriesY1 - (slope * weightX1);

        // Weight in pounds
        double weightInPounds = kgToPounds * userWeight;

        // Calorie burn rate/ hour for the user
        double burnRatePerHour = slope * weightInPounds + yIntercept;

        // Calorie burn rate/minute
        double burnRatePerMin = burnRatePerHour / hrToMinutes;

        // Minutes they could walk based on energy consumption
        double walkConsumption = totalCalories / burnRatePerMin;

        double walkConsumptionPerHour = walkConsumption / hrToMinutes; // walk consumption per hour
        double speedWalk = milesToKm * walkingSpeed; // converting the walking speed from miles to km
        double distance = walkConsumptionPerHour * speedWalk; // Calculation of how far the user could walk

        // calculating the stride length in centimeters
        double strideLength = userHeight * 0.43; // this gives me stride length. 0.43 is part of the formular given in
        // the question

        // converting from centimeter to meters
        double strideLengthM = strideLength / meterToCenti;

        double distanceM = distance * kmToMeter; // convertion of distance from Km to M
        double steps = distanceM / strideLengthM; // calculation of steps

        // formular for circumference of a circle is pi* diameter
        double track = Math.PI * diameter; // This gives me the total size of the track

        // the lap Calculation
        double lap = distanceM / track;

        // printing the total calories
        System.out.println(numEaten + " Carrot contain a total of " + totalCalories + " calories.");

        // Printing the user weight
        System.out.print("You are " + userWeight + " Kilograms or ");
        System.out.printf(" %.2f pounds.", weightInPounds);

        // Printing the user burn rate per minute
        System.out.printf("\n When walking, you consume %.2f calories per minute.", burnRatePerMin);

        // Printing the minutes used to walk
        System.out.printf("\nYou would be able to walk %.2f minutes", walkConsumption);
        System.out.print(" if you ate " + numEaten + " carrots.");

        // Printing how far the user can walk
        System.out.printf("\nYou would be able to walk %.2f Km.", distance);

        // Printing the user toal steps
        System.out.printf("\nIn time you will take %.0f steps.", steps);

        // Printing the laps
        System.out.printf("\nYou will take %.2f laps around the track.", lap);

        System.out.println("\nProgram terminated normally.");
    }

}
