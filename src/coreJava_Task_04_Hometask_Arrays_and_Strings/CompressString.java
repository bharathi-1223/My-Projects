package coreJava_Task_04_Hometask_Arrays_and_Strings;

import java.util.Scanner;

public class CompressString {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the string to be compressed:");
		String input = scanner.nextLine();
		String compressedString = compressString(input);
		System.out.println("Compressed string: " + compressedString);

		scanner.close();
	}

	public static String compressString(String str) {
		StringBuilder compressed = new StringBuilder();
		int count = 1;

		for (int i = 0; i < str.length(); i++) {

			if (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1)) {
				count++;
			} else {

				compressed.append(str.charAt(i));
				compressed.append(count);
				count = 1;
			}
		}

		return compressed.length() < str.length() ? compressed.toString() : str;
	}
}
