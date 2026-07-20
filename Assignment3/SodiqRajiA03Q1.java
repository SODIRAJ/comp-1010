import java.util.Scanner;

/*
* COMP 1010 SECTION [A03]
* INSTRUCTOR: [Name of your instructor]
* STUDENT NUMBER: [Student 7969479]
* ASSIGNMENT: [Assignment 3]
* QUESTION: [Question 1]
*
* PURPOSE: [It helps people decide how much to feed their dog per day]
*/
public class SodiqRajiA03Q1 {
    static final double CUP_PER_POUND = 0.25; // cup per weight if not puppy
    static final double AGE = 0.5; // cup per weight if it is puppy
    static final double DISTANCE_PER_4MILES = 0.25;// additional cup per 4 miles walked
    static final int MILES_DIST = 4; // miles walked per 4miles of total distance walked
    static final int BREED_LEBRA_GOLDEN = 5; // additional cup based on breed and weight
    static final int BREED_GERMAN = 7; // additional cup based on breed and weight
    static final int BREED_BERNESE = 10; // additional cup based on breed and weight
    static final int OVERWEIGHT = 1; // for overweight puppy and not puppy

    public static void main(String[] args) {
        Scanner keyIn = new Scanner(System.in);

        // Calling my methods and assigning them to a variable
        double weight = readWeight(keyIn);
        boolean age = isReadIsPuppy(keyIn);
        char breed = readDogBreed(keyIn);
        double activity = readActivityLevel(keyIn);

        // calling my print method
        printFoodAmount(weight, age, activity, breed);

        keyIn.close();
    }

    /*
     * Purpose: [To convert kg to pounds]
     * Parameters:[double weight - the weight in kg ]
     * Return: [double - the weight in pounds]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static double convertKGtoLG(double weight) {
        double kgToLb = 2.2046; // conversion from KG to LB
        return weight * kgToLb;

    }

    /*
     * Purpose: [To provide weight of the dog entered by the user in pound]
     * Parameters:[scanner s - the user input]
     * Return: [double - the weight of the user in pounds]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static double readWeight(Scanner s) {
        double weight; // the weight of the dog in pounds

        // Asking the user to input in appropriate option
        System.out.print("Enter the letter 'K' for kilograms or 'p' for pounds: ");
        char input = s.next().charAt(0);// this gets the first character inputed by the user

        // this check the user input and store the input in pounds
        if ((input == 'p') || (input == 'P')) {
            System.out.print("Enter the weight in Pounds: ");
            weight = s.nextDouble();
        }

        // this check the user input and convert the input to pounds using convertKGtoLG
        // method
        else if ((input == 'k') || (input == 'K')) {
            System.out.print("Enter the weight in Kilogram: ");
            double weightKm = s.nextDouble();
            weight = convertKGtoLG(weightKm);
        }

        // this check for invalid input
        else {
            System.out.print("Invalid input, The weight is considered has pounds: ");
            weight = s.nextDouble();
        }
        return weight;
    }

    /*
     * Purpose: [It get the age of the puppy ]
     * Parameters:[Scanner s - the user input ]
     * Return: [boolean - the age of the dog]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static boolean isReadIsPuppy(Scanner s) {
        boolean dogAge; // declaring a boolean for the age

        // Asking the user to input in appropriate option
        System.out.print("Enter 'y' if the dog is a puppy or 'n' if it is not a puppy: ");
        char input = s.next().charAt(0);// this gets the first character inputed by the user
        if ((input == 'y' || (input == 'Y'))) {
            dogAge = true;
        } else if ((input == 'n' || (input == 'N'))) {
            dogAge = false;
        } else {
            System.out.println("It is not a puppy");
            dogAge = false;
        }
        return dogAge;
    }

    /*
     * Purpose: [It convert my distance to miles]
     * Parameters:[double distkm - the distance covered in km]
     * Return: [double - It returns distance covered by the dog in miles]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static double convertKmToMi(double distKm) {
        double kmToMl = 0.621; // conversion from km to miles
        return kmToMl * distKm;
    }

    /*
     * Purpose: [It returns the distance covered by the dog in miles]
     * Parameters:[Scanner s - the user input in km or miles ]
     * Return: [double - the distace in miles]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static double readActivityLevel(Scanner s) {
        double distance; // this is used to return the distance covered by the dog
        // Asking the user to input appropriate option
        System.out.print("Enter 'K' for distance in kilometer or 'm' for distance in miles: ");
        char input = s.next().charAt(0);// this gets the first character inputed by the user

        // this check the user input and convert the input to miles using convertKmtoMi
        // method
        if ((input == 'k') || (input == 'K')) {
            System.out.println("Enter the walking distance of the dog in kilometer: ");
            double distanceKm = s.nextDouble();
            distance = convertKmToMi(distanceKm);
        }

        // this check the user input and store it as miles
        else if ((input == 'm') || (input == 'M')) {
            System.out.print("Enter the walking distance of the dog in miles: ");
            distance = s.nextDouble();
        }

        // this check for invalid input and assign the input to miles
        else {
            System.out.print("Wrong input, This gives the walking distance in miles: ");
            distance = s.nextDouble();
        }
        return distance;
    }

    /*
     * Purpose: [It gets the breed of the dog]
     * Parameters:[Scanner s - the user input ]
     * Return: [char - the breed of the dog]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static char readDogBreed(Scanner s) {
        char breed; // this is used to return the breed type

        // asking the user to choose the appropriate breed
        System.out.println(
                "Enter a letter to represent the following:\n[l] Labrador\n [r] Golden Retriever\n [g] German Shepherd\n [b] Bernese Mountain Dog\n [o] Other");
        char input = s.next().charAt(0); // this gets the first character inputed by the user
        if ((input == 'l') || (input == 'L')) {
            breed = 'l';
        } else if ((input == 'r') || (input == 'R')) {
            breed = 'r';
        } else if ((input == 'g') || (input == 'G')) {
            breed = 'g';
        } else if ((input == 'b') || (input == 'B')) {
            breed = 'b';
        } else if ((input == 'o') || (input == 'O')) {
            breed = 'o';
        } else {
            System.out.println("The dog breed is classified under other");
            breed = 'o';
        }
        return breed;
    }

    /*
     * Purpose: [It get the amount to feed the dog]
     * Parameters:[double poundsLb - the weight of the dog in pounds,
     * double dogAge - the age of thwe dog,
     * double distance-the walking distance covered by the dog,
     * char dogBreed- the breed of the dog]
     * Return: [double - the amount of food to feed the dog]
     * Global used:[CUP_PER_POUND, AGE, DISTANCE_PER_4MILES, MILES_DIST,
     * BREED_LEBRA_GOLDEN, BREED_GERMAN, BREED_BERNESE]
     */
    static double findFoodAmount(double poundsLb, boolean dogAge, double distance, char dogBreed) {
        double foodAmount; // declaring a variable I can use to return the amount of food
        boolean check = false; // declaring a boolean and initalizing it for my conditional statements
        double weightAmount = (CUP_PER_POUND * poundsLb); // amount to feed a dog that is not puppy based on weight
        double ageAmount = poundsLb * AGE; // amount to feed a puppy based on weight
        double distanceAmount = (distance / MILES_DIST) * DISTANCE_PER_4MILES; // addtional food added based on distance
                                                                               // covered
        double labradorGolden = (poundsLb / BREED_LEBRA_GOLDEN) * CUP_PER_POUND;// additional food based on
                                                                                // breed:Labrador and Golden Retrievers
        double german = (poundsLb / BREED_GERMAN) * CUP_PER_POUND; // additional food based on breed:German Shepherd
        double bernese = (poundsLb / BREED_BERNESE) * CUP_PER_POUND; // additional food based on breed:Bernese Mountain
                                                                     // Dogs
        // this returns the amount of food to feed Labrador and Golden Retrievers that
        // is not a puppy
        if ((dogAge == check) && ((dogBreed == 'l') || (dogBreed == 'r'))) {
            if (poundsLb > 80) {
                foodAmount = weightAmount + distanceAmount + labradorGolden - OVERWEIGHT;
            } else {
                foodAmount = (weightAmount + distanceAmount + labradorGolden);
            }
        }

        // this returns the amount of food to feed German Shepherd that is not a puppy
        else if ((dogAge == check) && (dogBreed == 'g')) {
            if (poundsLb > 80) {
                foodAmount = (weightAmount + distanceAmount + german) - OVERWEIGHT;
            } else {
                foodAmount = (weightAmount + distanceAmount + german);
            }

            // this returns the amount of food to feed Bernese Mountain Dogs that is not a
            // puppy
        } else if ((dogAge == check) && (dogBreed == 'b')) {
            if (poundsLb > 90) {
                foodAmount = (weightAmount + distanceAmount) - bernese - OVERWEIGHT;
            } else {
                foodAmount = (weightAmount + distanceAmount) - bernese;
            }

            // this returns the amount of food to feed other dogs that is not puppy
        } else if ((dogAge == check) && (dogBreed == 'o')) {
            foodAmount = (weightAmount + distanceAmount);
        }

        // this returns the amount of food to feed Bernese Mountain Dogs that is a puppy
        else if ((dogAge != check) && (dogBreed == 'b')) {
            if (poundsLb < 80) {
                foodAmount = (ageAmount + distanceAmount) - bernese - OVERWEIGHT;
            } else {
                foodAmount = (ageAmount + distanceAmount) - bernese;
            }

            // this returns the amount of food to feed German Shepherd that is a puppy
        } else if ((dogAge != check) && (dogBreed == 'g')) {
            if (poundsLb < 80) {
                foodAmount = (ageAmount + distanceAmount + german) - OVERWEIGHT;
            } else {
                foodAmount = (ageAmount + distanceAmount + german);
            }
        }

        // this returns the amount of food to Labrador and Golden Retrievers that is a
        // puppy
        else if ((dogAge != check) && ((dogBreed == 'l') || (dogBreed == 'r'))) {
            if (poundsLb < 80) {
                foodAmount = (ageAmount + distanceAmount + labradorGolden) - OVERWEIGHT;
            } else {
                foodAmount = (ageAmount + distanceAmount + labradorGolden);
            }
        }

        // this returns the amount of food to feed other dogs that is puppy
        else {
            foodAmount = (ageAmount + distanceAmount) - OVERWEIGHT;
        }

        return foodAmount;
    }

    /*
     * Purpose: [It prints out my outputs]
     * Parameters:[double poundsLb - the weight of the dog in pounds,
     * double dogAge - the age of thwe dog,
     * double distance-the walking distance covered by the dog,
     * char dogBreed- the breed of the dog] ]
     * Return: [It is not returning anything]
     * Global used:[the user will expect that no globals are accessed.]
     */
    static void printFoodAmount(double poundsLb, boolean dogAge, double distance, char dogBreed) {
        System.out.printf("Feed your dog %.1f cups of food", findFoodAmount(poundsLb, dogAge, distance, dogBreed));
    }
}
