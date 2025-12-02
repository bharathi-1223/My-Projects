package coreJava_Task_03_Hometask_Loops;

import java.lang.annotation.Target;
import java.util.Scanner;

public class FrequencyOfChar {

	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Get the input string from the user
	        System.out.print("Enter a string: ");
	        String inputString = scanner.nextLine();

	        // Get the character to search for from the user
	        System.out.print("Enter a character to search for: ");
	        char searchChar = scanner.next().charAt(0);

	        // Convert both the input string and search character to lower case for case-insensitive comparison
	        inputString = inputString.toLowerCase();
	        searchChar = Character.toLowerCase(searchChar);

	        int count = 0;
	        int index = 0;

	        // Use a do-while loop to count occurrences of the search character
	        do {
	            if (inputString.charAt(index) == searchChar) {
	                count++;
	            }
	            index++;
	        } while (index < inputString.length());

	        // Output the result
	        System.out.println("The character '" + searchChar + "' appears " + count + " times in the string.");

	        scanner.close();
	    }
	}

