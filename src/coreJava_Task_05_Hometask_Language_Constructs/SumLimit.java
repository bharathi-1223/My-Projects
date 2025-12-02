package coreJava_Task_05_Hometask_Language_Constructs;

public class SumLimit {

	public static void main(String[] args) {

		int a1 = 8, b1 = 3;
		int sum1 = a1 + b1;
		int lengthA1 = String.valueOf(a1).length();
		int lengthSum1 = String.valueOf(sum1).length();
		int result1 = (lengthSum1 == lengthA1) ? sum1 : a1;
		System.out.println(result1);

	}
}
