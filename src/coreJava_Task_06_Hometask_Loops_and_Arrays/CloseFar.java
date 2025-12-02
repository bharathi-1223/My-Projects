package coreJava_Task_06_Hometask_Loops_and_Arrays;

public class CloseFar {

	public static void main(String[] args) {

		int a1 = 1, b1 = 2, c1 = 10;

		boolean result1 = (Math.abs(a1 - b1) <= 1 && Math.abs(a1 - c1) >= 2 && Math.abs(b1 - c1) >= 2)
				|| (Math.abs(a1 - c1) <= 1 && Math.abs(a1 - b1) >= 2 && Math.abs(c1 - b1) >= 2);
		System.out.println(result1); 

	}
}
