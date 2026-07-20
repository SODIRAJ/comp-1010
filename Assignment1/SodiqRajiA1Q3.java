/*
* COMP 1010 SECTION [A03]
* INSTRUCTOR: [Mr. Stewart Wilcox]
* STUDENT NUMBER: [ 7969479]
* ASSIGNMENT: [Assignment 1]
* QUESTION: [Question 3]
*
* PURPOSE: [Calculating and printing out pace per KM and pace per Mile in minute and seconds; also, calculating and 
            printing out predicted finish time for different distance in hour minute and seconds  ]
*/

import java.util.Scanner;

public class SodiqRajiA1Q3 {
    public static void main(String[] args) {

        final int hrToMinutes = 60; // 1 hr = 60 minutes
        final double kmToMiles = 0.621; // 1km = 0.62miles
        final double halfMarathon = 13.1; // distance for the prediction
        final double fullMarathon = 26.2; // distance for the prediction
        final double milesToKm = 0.621; // 1mile = 0.621km
        final int hrToSeconds = hrToMinutes * hrToMinutes;
        final int km1 = 5; // distance for the prediction
        final int km2 = 10; // distance for the prediction
        final int disTrial = 1; // distance for time trial;

        Scanner scnr = new Scanner(System.in);

        System.out.print("Enter the race distance (in kilometres): ");
        double raceDistance = scnr.nextDouble(); // accepting value for distance
        System.out.print("Enter your finish time (as hh:mm:ss). Include zeros if applicable: ");
        String time = scnr.next();// accepting values for time

        // Getting my string Index
        int firstPosition = time.indexOf(":");
        int secondPosition = time.indexOf(":", firstPosition + 1);

        // Getting the string
        String hourS = time.substring(0, firstPosition);
        String minS = time.substring(firstPosition + 1, secondPosition);
        String second = time.substring(secondPosition + 1);

        // Conversion from string to Integer
        int hoursD = Integer.parseInt(hourS);
        int minD = Integer.parseInt(minS);
        int secondsD = Integer.parseInt(second);

        // Convert distance from km to miles
        double distInMiles = raceDistance * kmToMiles;

        // converting user input hour to seconds
        double hourToSeconds = hoursD * hrToMinutes * hrToMinutes;

        // convert user input seconds to min
        double minToSeconds = minD * hrToMinutes;

        // total seconds
        double totalTime = hourToSeconds + minToSeconds + secondsD;

        // time in seconds per km
        double secondsPerKm = (totalTime / raceDistance);

        // time in seconds per Miles
        double secondPerMiles = totalTime / distInMiles;

        // Calculating the minute for KM and miles
        int minuteKm = (int) (secondsPerKm / hrToMinutes);
        int minuteM = (int) (secondPerMiles / hrToMinutes);

        // calculating the seconds for KM and Miles
        double secondkm = secondsPerKm % hrToMinutes;
        double secondM = secondPerMiles % hrToMinutes;

        // printing my outputs
        System.out.print("Your race pace was " + minuteKm + ":");
        System.out.printf("%.1f per km or ", secondkm);
        System.out.print(minuteM + ":");
        System.out.printf("%.1f per mile.", secondM);

        System.out.print("\n\nEnter your 1-mile time, to the nearest second, as mm:ss. Include zeros if applicable:");
        String mileTime = scnr.next();

        // Getting my string Index
        int minutePosition = mileTime.indexOf(":");

        // Getting the string
        String mileMinute = mileTime.substring(0, minutePosition);
        String mileSeconds = mileTime.substring(minutePosition + 1);

        // Conversion from string to Integer
        double numMinute = Double.parseDouble(mileMinute);
        double numSeconds = Double.parseDouble(mileSeconds);

        double minuteS = numMinute * hrToMinutes; // converting minute to seconds
        double totalSeconds = minuteS + numSeconds; // total time in seconds

        // time to run for 5km
        double kmToMiles1 = km1 * milesToKm; // conversion from km to miles
        double time1 = (kmToMiles1 / disTrial) * totalSeconds * 1.05; // predicted finish time
        int hourFive = (int) (time1 / hrToSeconds); // time in hour
        int minFive = (int) (time1 % hrToSeconds) / hrToMinutes; // time in minute
        double secondFive = (int) (time1 % hrToSeconds) % hrToMinutes; // time in seconds

        // time to run for 10km
        double kmToMiles2 = km2 * milesToKm; // conversion from km to miles
        double time2 = (kmToMiles2 / disTrial) * totalSeconds * 1.05; // predicted finish time
        int hourTen = (int) (time2 / hrToSeconds); // time in hour
        int minTen = (int) (time2 % hrToSeconds) / hrToMinutes; // time in minute
        int secondTen = (int) (time2 % hrToMinutes) % hrToMinutes; // time in seconds

        // time to run for half marathon
        double time3 = halfMarathon / disTrial * totalSeconds * 1.05; // predicted finish time
        int hrMarathon = (int) (time3 / hrToSeconds);// time in hour
        int minMarathon = (int) (time3 % hrToSeconds) / hrToMinutes; // time in minute
        double secMarathon = (int) (time3 % hrToSeconds) % hrToMinutes; // time in seconds

        // time to run for A marathon
        double time4 = fullMarathon / disTrial * totalSeconds * 1.05; // predicted finish time
        int hourMarathon = (int) (time4 / hrToSeconds); // time in hour
        int minutesMarathon = (int) (time4 % hrToSeconds) / hrToMinutes;// time in minute
        double secondMarathon = (int) (time4 % hrToSeconds) % hrToMinutes; // time in seconds

        // printing out my outputs
        System.out.print("Your predicted " + km1 + "km time is ");
        System.out.print(hourFive + ":" + minFive + ":");
        System.out.printf("%.0f", secondFive);

        System.out.print("\nYour predicted " + km2 + "km time is ");
        System.out.print(hourTen + ":" + minTen + ":" + secondTen);

        System.out.print("\nYour predicted marathon time is ");
        System.out.print(hrMarathon + ":" + minMarathon + ":" + secMarathon);

        System.out.print("\nYour predicted marathon time is ");
        System.out.print(hourMarathon + ":" + minutesMarathon + ":" + secondMarathon);

        System.out.println("\nProgram terminated normally");

        scnr.close();
    }
}
