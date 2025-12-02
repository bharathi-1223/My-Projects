package Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SecondLargestNum {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(3, 5, 7, 2, 8, 6, 4, 7, 5, 9);

		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;

		for (int i = 0; i < numbers.size(); i++) {
			int currentNumber = numbers.get(i);
			if (currentNumber > largest) {
				secondLargest = largest;
				largest = currentNumber;
			} else if (currentNumber > secondLargest && currentNumber != largest) {
				secondLargest = currentNumber;
			}
		}

		if (secondLargest == Integer.MIN_VALUE) {
			System.out.println("There is no second largest number.");
		} else {
			System.out.println("The second largest number is: " + secondLargest);
		}
	}
}
