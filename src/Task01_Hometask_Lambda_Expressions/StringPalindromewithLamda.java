package Task01_Hometask_Lambda_Expressions;

import java.util.stream.IntStream;

public class StringPalindromewithLamda {

	public static void main(String[] args) {
		String s = "sos";
		String s1 = s.toLowerCase();
		boolean isPalindrome = IntStream.range(0, s1.length() / 2)
				.allMatch(i -> s1.charAt(i) == s1.charAt(s1.length() - i - 1));
		System.out.println( s + "\" a palindrome "+ isPalindrome);

	}
}
