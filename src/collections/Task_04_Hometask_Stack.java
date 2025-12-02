package collections;

import java.util.Scanner;
import java.util.Stack;

public class Task_04_Hometask_Stack {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		while (scanner.hasNextLine()) {
			String input = scanner.nextLine();
			System.out.println(isBalanced(input));
		}

		scanner.close();
	}

	public static boolean isBalanced(String s) {
		Stack<Character> stack = new Stack<>();

		for (char ch : s.toCharArray()) {
			if (ch == '{' || ch == '[' || ch == '(') {
				stack.push(ch);
			} else if (ch == '}' || ch == ']' || ch == ')') {
				if (stack.isEmpty()) {
					return false;
				}
				char top = stack.pop();
				if (!isMatchingPair(top, ch)) {
					return false;
				}
			}
		}

		return stack.isEmpty();
	}

	private static boolean isMatchingPair(char open, char close) {
		return (open == '{' && close == '}') || (open == '[' && close == ']') || (open == '(' && close == ')');
	}
}
