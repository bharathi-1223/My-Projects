package coreJava_Task_05_Hometask_Language_Constructs;

import java.util.Scanner;

public class NumberSix {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int a = s.nextInt();
		int b = s.nextInt();
		if (a == 6 || b == 6 || a + b == 6 || Math.abs(a - b) == 6) {
			System.out.println("True");
		} else {
			System.out.println("False");
		}

	}
}
