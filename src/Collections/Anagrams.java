package Collections;

import java.util.Arrays;
import java.util.Collections;

public class Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="listen";
		String s2="silent";
		char[] c1=s1.toCharArray();
		char[] c2=s2.toCharArray();
		Arrays.sort(c1);
		Arrays.sort(c2);
         System.out.println(c1);
         System.out.println(c2);
		if(c1.equals(c2))
		{
		System.out.println("Anagrams");
		}
		else
		{
		System.out.println("not anagrams");
		}

	}

}
