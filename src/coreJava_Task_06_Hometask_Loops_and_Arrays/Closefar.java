package coreJava_Task_06_Hometask_Loops_and_Arrays;

public class Closefar {

	private static boolean isClose(int x, int y) {
		return Math.abs(x - y) <= 1;
	}

	private static boolean isFar(int x, int y) {
		return Math.abs(x - y) >= 2;
	}

	public static boolean closeFar(int a, int b, int c) {

		boolean bCloseToA = isClose(a, b);
		boolean cFarFromA = isFar(a, c);
		boolean cFarFromB = isFar(b, c);

		boolean cCloseToA = isClose(a, c);
		boolean bFarFromA = isFar(a, b);
		boolean bFarFromC = isFar(b, c);

		return (bCloseToA && cFarFromA && cFarFromB) || (cCloseToA && bFarFromA && bFarFromC);
	}

	public static void main(String[] args) {

		System.out.println(closeFar(1, 2, 10));
		System.out.println(closeFar(1, 2, 3));
		System.out.println(closeFar(4, 1, 3));
	}
}
