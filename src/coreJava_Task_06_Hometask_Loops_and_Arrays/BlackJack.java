package coreJava_Task_06_Hometask_Loops_and_Arrays;

public class BlackJack {

	public static void main(String[] args) {

		int a1 = 19, b1 = 29;

		int result1;
		if (a1 > 21 && b1 > 21) {
			result1 = 0;
		} else if (a1 > 21) {
			result1 = b1;
		} else if (b1 > 21) {
			result1 = a1;
		} else {
			result1 = Math.max(a1, b1);
		}
		System.out.println(result1);

	}
}
