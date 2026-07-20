import java.util.Scanner;

/* COMP 1010 SECTION [A03]
* INSTRUCTOR: [Stewart Wilcox]
* STUDENT NUMBER: [Student 7969479]
* ASSIGNMENT: [Assignment 5]
* QUESTION: [Question 2]
* PURPOSE: [Using prime numbers to decrypt a message]
*/

public class SodiqRajiA5Q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get the number of characters in the encrypted message
        System.out.print("Enter the number of characters in the encrypted message: ");
        int num = scanner.nextInt();

        scanner.nextLine();

        // Get the prime numbers from the user i
        System.out.print("Enter the first " + num + " prime numbers (not necessarily in sorted order): ");
        String primes = scanner.nextLine();

        // splitting my string
        String[] splitPrimes = primes.split(" ");

        // declaring an int array and allocating size of my splitPrimes
        int[] primesInt = new int[splitPrimes.length];

        // converting my splitPrimes to int and assigning it to primesInt
        for (int i = 0; i < splitPrimes.length; i++) {
            primesInt[i] = Integer.parseInt(splitPrimes[i]);
        }

        // Get the encrypted message from the user
        System.out.print("Enter the encrypted message with " + num + " characters: ");
        String encryptedMessage = scanner.nextLine();

        // Validate the length of the encrypted message
        if (encryptedMessage.length() != num) {
            System.out.println("Invalid input! The length of the encrypted message should be " + num + ".");
        } else {
            String[] word = encryptedMessage.split("");
            decrypt(primesInt, word);
            String decrypt = "";

            for (int i = 0; i < word.length; i++) {
                decrypt += word[i];
            }
            // Print the decrypted message
            System.out.print("The decrypted message is: " + decrypt);
        }
        scanner.close();
    }

    /*
     * Purpose: [It sorts my word and prime array]
     * Parameters:[int[] primes - Array of prime numbers, String[] word - Array of
     * encrypted word ]
     * Return: [It returns nothing]
     * Global used:[No global accessed]
     */
    static void decrypt(int[] primes, String[] word) {
        int sizeOfArray = primes.length;
        for (int i = 0; i < sizeOfArray; i++) {
            for (int j = i + 1; j < sizeOfArray; j++) {
                // swap primes and word position

                int temp = primes[i];
                String tempStr = word[i];

                if (primes[i] > primes[j]) {
                    primes[i] = primes[j];
                    primes[j] = temp;

                    word[i] = word[j];
                    word[j] = tempStr;
                }
            }
        }
    }
}
