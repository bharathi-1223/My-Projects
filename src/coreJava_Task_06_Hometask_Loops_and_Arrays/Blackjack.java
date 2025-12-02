package coreJava_Task_06_Hometask_Loops_and_Arrays;

public class Blackjack {

	public static int blackjack(int a, int b) {

		if (a > 21 && b > 21) {
			return 0;
		}

		if (a > 21) {
			return b;
		}
		if (b > 21) {
			return a;
		}

		return Math.max(a, b);
	}

	public static void main(String[] args) {
		// Test cases
		System.out.println(blackjack(19, 21)); // Output: 21
		System.out.println(blackjack(21, 19)); // Output: 21
		System.out.println(blackjack(19, 22)); // Output: 19
		System.out.println(blackjack(22, 22)); // Output: 0
	}
}
