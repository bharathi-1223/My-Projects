package coreJava_Task_03_Hometask_Loops;

import java.util.Scanner;

public class ReverseAstring {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		if(s.length()>1)
		{
			String rev=" ";
			for(int i=s.length()-1;i>=0;i--)
			{
				rev=rev+s.charAt(i);
			}
			
			System.out.println("Reversed string is:"+rev);
		}
		
		else if(s.length()==1)
		{
			System.out.println("Reversed string is : " +s);
		}
		else
		{
			System.out.print("Entered empty string");
		}

	}

}
