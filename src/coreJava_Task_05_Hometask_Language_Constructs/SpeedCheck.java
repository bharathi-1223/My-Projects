package coreJava_Task_05_Hometask_Language_Constructs;

import java.util.Scanner;

public class SpeedCheck {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int speed = s.nextInt();

		System.out.println("Is it your birthday? (true/false):");
		boolean isBirthday = s.nextBoolean();

		if (isBirthday) {
			speed -= 5;
		}
		int result;
		if (speed <= 60) {
			result = 0; // No ticket
		} else if (speed <= 80) {
			result = 1; // Small ticket
		} else {
			result = 2; // Big ticket
		}

		// Print the result
		System.out.println("Result: " + result);

	}
	
}
