package coreJava_Task_06_Hometask_Loops_and_Arrays;

public class Evenlyspaced {

	public static boolean evenlySpaced(int a, int b, int c) {

		int[] values = { a, b, c };
		java.util.Arrays.sort(values);

		int small = values[0];
		int medium = values[1];
		int large = values[2];

		return (medium - small) == (large - medium);
	}

	public static void main(String[] args) {

		System.out.println(evenlySpaced(2, 4, 6));
		System.out.println(evenlySpaced(4, 6, 2));
		System.out.println(evenlySpaced(4, 6, 3));
	}
}
