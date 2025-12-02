package coreJava_Task_05_Hometask_Language_Constructs;

public class NumberCheck {

	public static void main(String[] args) {
		int a = 1;
		int b = 2;
		int c = 4;
		boolean x = false;

		boolean result;
		if (x) {
			result = c > b;
		} else {
			result = b > a && c > b;
		}

		System.out.println("Result: " + result);
	}
}
