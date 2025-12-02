package coreJava_Task_05_Hometask_Language_Constructs;

import java.util.Scanner;

public class Party {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		System.out.println("Enter the amount for tea:");
		int tea = s.nextInt();
		System.out.println("Enter the amount for candy:");
		int candy = s.nextInt();

		int outcomeOfParty = 0;
		if (tea < 5 || candy < 5) {
			outcomeOfParty = 0;
		} else if (tea >= 2 * candy || candy >= 2 * tea) {
			outcomeOfParty = 2;
		} else if (tea == 5 || candy == 5) {
			outcomeOfParty = 1;
		}

		// Print the outcome
		System.out.println("Party outcome: " + outcomeOfParty);

	}
}
