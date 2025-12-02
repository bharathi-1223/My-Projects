package coreJava_Task_06_Hometask_Loops_and_Arrays;

public class Chocolatepack {

	public static int makeChocolate(int small, int big, int goal) {

		int maxBigBars = Math.min(big, goal / 5);

		int remainingWeight = goal - (maxBigBars * 5);

		if (remainingWeight <= small) {
			return remainingWeight;
		} else {
			return -1;
		}
	}

	public static void main(String[] args) {
		System.out.println(makeChocolate(4, 1, 9));
		System.out.println(makeChocolate(4, 1, 10));
		System.out.println(makeChocolate(4, 1, 7));
	}

}
