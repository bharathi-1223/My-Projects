package coreJava_Task_05_Hometask_Language_Constructs;

public class DigitsChecking {

	public static void main(String[] args) {
		int n1 = 12;
		int n2 = 23;

		int n1LeftDigit = n1 / 10;
		int n1RightDigit = n1 % 10;

		int n2LeftDigit = n2 / 10;
		int n2RightDigit = n2 % 10;

		
		boolean result = (n1RightDigit == n2LeftDigit || n1LeftDigit == n2RightDigit
				|| n1RightDigit == n2LeftDigit || n1RightDigit == n2RightDigit);

		System.out.println("Result: " + result);
	}
}
