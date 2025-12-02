package Task01_Hometask_Lambda_Expressions;

import java.util.stream.IntStream;

public class StringRotationWithLamda {

	public static void main(String[] args) {

		String s1 = "abc";
		String s2 = "cba";

		if (s1.length() != s2.length()) {
			System.out.println(s1 + " and " + s2 + " are not rotations of each other.");
			return;
		}

		String concatenated = s1 + s2;

		boolean isRotation = IntStream.range(0, concatenated.length() - s2.length() + 1)
				.anyMatch(i -> concatenated.substring(i, i + s2.length()).equals(s2));

		if (isRotation) {
			System.out.println(s1 + " and " + s2 + " are rotations of each other.");
		} else {
			System.out.println(s1 + " and " + s2 + " are not rotations of each other.");
		}
	}
}
