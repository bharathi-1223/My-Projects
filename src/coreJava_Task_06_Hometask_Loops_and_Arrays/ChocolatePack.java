package coreJava_Task_06_Hometask_Loops_and_Arrays;

public class ChocolatePack {

	public static void main(String[] args) {
		
		int small1 = 4, big1 = 1, goal1 = 9;
		int bigBarsUsed1 = Math.min(goal1 / 5, big1);
		int remainingGoal1 = goal1 - bigBarsUsed1 * 5;
		int result1 = (remainingGoal1 <= small1) ? remainingGoal1 : -1;
		System.out.println(result1);
	}
}
