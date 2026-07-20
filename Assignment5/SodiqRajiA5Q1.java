import java.util.Scanner;

/* COMP 1010 SECTION [A03]
* INSTRUCTOR: [Stewart Wilcox]
* STUDENT NUMBER: [Student 7969479]
* ASSIGNMENT: [Assignment 5]
* QUESTION: [Question 1]
* PURPOSE: [To create a prototype of a digital phonebook for a company]
*/

public class SodiqRajiA5Q1 {
    public static void main(String[] args) {
        Scanner keyIn = new Scanner(System.in);

        final int ARRAY_SIZE = 1000;
        int[] id = new int[ARRAY_SIZE];
        String[] name = new String[ARRAY_SIZE];
        String[] email = new String[ARRAY_SIZE];
        String[] phoneNumber = new String[ARRAY_SIZE];

        int size = 0; // keep track of the PFA

        boolean check = true;
        do {
            System.out.println("#################### PhoneBook Software ########################");
            System.out.print("1. Insert\n2. Delete\n3. Search\n4. Update\n5. Statistics\n6. Exit\n");
            char option = optionValidation(keyIn);
            switch (option) {
                case '1':
                    insert(id, name, email, phoneNumber, size, keyIn);
                    size++;
                    break;
                case '2':
                    delete(id, name, email, phoneNumber, size, keyIn);
                    size--;
                    break;
                case '3':
                    search(id, name, email, phoneNumber, size, keyIn);
                    break;
                case '4':
                    update(id, name, email, phoneNumber, size, keyIn);
                    break;
                case '5':
                    statistics(id, name, email, phoneNumber, size);
                    break;
                case '6':
                    check = false;
                    System.out.println("############ Terminated the program ##############");
                    break;
                default:
                    break;
            }
        } while (check);
        keyIn.close();
    }

    /*
     * Purpose: [It add employee information to the phone book]
     * Parameters:[int[] id - Array of employee id,String[] name -Array of employee
     * name, String[] email - Array of employee email, String[] phoneNumber - Array
     * of employee phone number, int size1 - size of PFA, Scanner s - It receives
     * user input]
     * Return: [It returns nothing]
     * Global used:[No global variable used]
     */

    static void insert(int[] id, String[] name, String[] email, String[] phoneNumber, int size, Scanner s) {
        System.out.println("\n############# Insert New Employee ################");
        s.nextLine();
        System.out.print("Enter the full name: ");
        name[size] = s.nextLine();
        System.out.print("Enter the email address: ");
        email[size] = s.nextLine();

        id[size] = size;

        boolean value = false;
        do {
            System.out.print("Enter a phone number in the format (xxx)xxx-xxxx: ");
            String input = s.nextLine();

            String num = "0123456789";// check for the user input
            boolean position = input.indexOf("(") == 0 && input.indexOf(")") == 4 && input.indexOf("-") == 8;
            if (input.length() == 13 && position) {
                for (int i = 0; i < input.length(); i++) {
                    value = (i != 0 && i != 4 && i != 8) && num.indexOf(input.charAt(i)) != -1;
                }
                if (value) {
                    phoneNumber[size] = input;
                }
            }
        } while (!value);

        System.out.println("############ The employee with the ID " + size + " is added ###########");
    }

    /*
     * Purpose: [It deletes the selected employee information]
     * Parameters:[int[] id - Array of employee id,String[] name -Array of employee
     * name, String[] email - Array of employee email, String[] phoneNumber - Array
     * of employee phone number, int size1 - size of PFA, Scanner s - It receives
     * user input]
     * Return: [It returns nothing]
     * Global used:[No global variable used]
     */

    static void delete(int[] id, String[] name, String[] email, String[] phoneNumber, int size, Scanner s) {
        System.out.println("############## Delete An Employee ################");
        System.out.print("Enter the ID to delete: ");
        String input = s.next();
        int index = validInput(input);
        if (index != -1) {
            int position = getIndex(id, size, index);
            if (position != -1) {
                if (position >= 0 && position <= size) {
                    for (int i = position; i < size - 1; i++) {
                        id[i] = id[i + 1];
                        name[i] = name[i + 1];
                        email[i] = email[i + 1];
                        phoneNumber[i] = phoneNumber[i + 1];
                    }
                    System.out.println("#### Successfully deleted employee with ID " + position + " ####");
                }
            } else {
                System.out.println("Invalid ID");
            }
        } else {
            System.out.println("Invalid ID");
        }

    }

    /*
     * Purpose: [It looks for ID]
     * Parameters:[int size - It keeps track of the PFA, int[] id - it receives the
     * id, int key - it receives the user input to search for ]
     * Return: [int - It returns the id number or -1 if not seen]
     * Global used:[No global variable used]
     */

    static int getIndex(int[] id, int size, int key) {
        int low = 0;
        int high = size ;
        int index = -1; // return this if the index is not found
        boolean found = false;
        while (low <= high && !found) {
            int mid = (low + high) / 2;
            if (id[mid] == key) {
                index = mid;
                found = true;
            } else if (id[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return index;

    }

    /*
     * Purpose: [It prints information of employee selected]
     * Parameters:[int[] id - Array of employee id,String[] name -Array of employee
     * name, String[] email - Array of employee email, String[] phoneNumber - Array
     * of employee phone number, int size1 - size of PFA, Scanner s - It receives
     * user input ]
     * Return: [It returns nothing]
     * Global used:[No global variable used]
     */

    static void search(int[] id, String[] name, String[] email, String[] phoneNumber, int size, Scanner s) {
        System.out.print("Enter the ID to search:");
        String input = s.next();
        int position = validInput(input);
        if (position != -1) {
            int index = getIndex(id, size, position);
            if (index != -1) {
                System.out.println("ID\t\tName\t\t\t Phone Number\t\tEmail");
                System.out.println(
                        id[index] + "\t\t" + name[index] + "\t\t" + phoneNumber[index] + "\t\t" + email[index]);
            } else {
                System.out.println("ID is not found");
            }
        } else {
            System.out.println("Invalid ID");
        }

    }

    /*
     * Purpose: [It update the selected employee information]
     * Parameters:[int[] id - Array of employee id,String[] name -Array of employee
     * name, String[] email - Array of employee email, String[] phoneNumber - Array
     * of employee phone number, int size1 - size of PFA, Scanner s - It receives
     * user input]
     * Return: [It returns nothing]
     * Global used:[No global variable used]
     */

    static void update(int[] id, String[] name, String[] email, String[] phoneNumber, int size1, Scanner s) {
        System.out.print("Enter the ID to update employee: ");
        String input = s.next();
        int index = validInput(input);
        if (index != -1) {
            int position = getIndex(id, size1, index);
            if (position != -1) {
                s.nextLine();
                System.out.print("Enter the full name: ");
                name[position] = s.nextLine();
                System.out.print("Enter the email address: ");
                email[position] = s.nextLine();
                System.out.print("Enter a valid phone number: ");
                phoneNumber[position] = s.nextLine();
                System.out
                        .println("################### The employee with the ID " + position
                                + " is updated ###############");
            } else {
                System.out.println("ID is not found");
            }
        } else {
            System.out.println("Invalid ID");
        }
    }

    /*
     * Purpose: [It prints employee information]
     * Parameters:[int[] id - Array of employee id,String[] name -Array of employee
     * name, String[] email - Array of employee email, String[] phoneNumber - Array
     * of employee phone number, int size - size of PFA ]
     * Return: [It returns nothing]
     * Global used:[No global variable used]
     */

    static void statistics(int[] id, String[] name, String[] email, String[] phoneNumber, int size) {
        System.out.println("######################## Records ######################");
        System.out.printf("ID\t\tName\t\t\tPhone Number\t\tEmail\n");
        for (int i = 0; i < size; i++) {
            System.out.printf(id[i] + "\t\t" + name[i] + "\t\t" + phoneNumber[i] + "\t\t" + email[i]);
            System.out.println();
        }
        System.out.println("############### Total existing employees = " + size + " ################");
    }

    /*
     * Purpose: [It ensure ID entered by the user is number]
     * Parameters:[String key - It receives input from the user ]
     * Return: [int - It returns a valid integer or -1 if incorrect]
     * Global used:[No global variable used]
     */

    static int validInput(String key) {
        String validInput = "0123456789"; // possible values I can get from my input
        boolean valid = false; // check the string inputed
        int index = -1;
        for (int i = 0; i < key.length(); i++) {
            valid = validInput.indexOf(key.charAt(i)) != -1;
        }
        if (valid) {
            index = Integer.parseInt(key);
        }
        return index;
    }

    /*
     * Purpose: [It validates input entered by the user for menu]
     * Parameters:[Scanner s - It receives input from the user ]
     * Return: [char - It returns a valid option for the menu]
     * Global used:[No global variable used]
     */

    static char optionValidation(Scanner s) {
        char menu = '/'; // My method will return menu
        boolean valid = false; // check for valid input
        do {
            System.out.print("Please enter your option (1 to 6): ");
            char option = s.next().charAt(0);
            if (option == '1' || option == '2' || option == '3' || option == '4' || option == '5'
                    || option == '6') {
                valid = true;
                menu = option;
            } else {
                valid = false;
                System.out.println("Input must be between 1 and 6");
            }
        } while (!valid);
        return menu;
    }
}
