package coreJava_Task_03_Hometask_Loops;

import java.util.Scanner;

public class PrintingEachCharInNewLine {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s=scan.nextLine();
		char[] arr=s.toCharArray();
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		

	}

}

