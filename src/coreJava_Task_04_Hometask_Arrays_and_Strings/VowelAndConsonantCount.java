package coreJava_Task_04_Hometask_Arrays_and_Strings;

import java.util.Scanner;

public class VowelAndConsonantCount {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		String s = scanner.nextLine();

		int vowels = 0, consonants = 0;

		s = s.toLowerCase();

		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
				if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o'
						|| s.charAt(i) == 'u') {
					vowels++;
				} else {
					consonants++;
				}
			}
		}
		System.out.println("Number of vowels: " + vowels);
		System.out.println("Number of consonants:" + consonants);

	}
}
