package coreJava_Task_04_Hometask_Arrays_and_Strings;

import java.util.Scanner;

public class Pyramid {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number of levels for the pyramid:");
		int levels = scanner.nextInt();
		printPyramid(levels);
		scanner.close();
	}

	public static void printPyramid(int levels) {
		for (int i = 1; i <= levels; i++) {
			for (int j = levels; j > i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= i; k++) {
				System.out.print(k + " ");
			}
			System.out.println();
		}
	}

}
