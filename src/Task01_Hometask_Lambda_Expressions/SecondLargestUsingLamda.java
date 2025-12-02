package Task01_Hometask_Lambda_Expressions;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SecondLargestUsingLamda {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(3, 5, 7, 2, 8, 6, 4, 7, 5, 9);

		Optional<Integer> secondLargest = numbers.stream().distinct() // Remove duplicates
				.sorted((a, b) -> b - a) // Sort in descending order
				.skip(1) // Skip the first (largest) element
				.findFirst(); // Get the second element

		if (secondLargest.isPresent()) {
			System.out.println("The second largest number is: " + secondLargest.get());
		} else {
			System.out.println("There is no second largest number.");
		}
	}
}
