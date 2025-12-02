package coreJava_Task_05_Hometask_Language_Constructs;

import java.util.Scanner;

public class LotteryTicket {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int a = s.nextInt();
		int b = s.nextInt();
		int c = s.nextInt();

		int ab = a + b;
		int bc = b + c;
		int ac = a + c;
		int result;
		if (ab == 10 || bc == 10 || ac == 10) {
			result = 10;
		} else if (ab == bc + 10 || ab == ac + 10) {
			result = 5;
		} else {
			result = 0;
		}
		System.out.println("Result: " + result);
	}
}
