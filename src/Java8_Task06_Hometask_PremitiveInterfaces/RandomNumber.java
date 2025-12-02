package Java8_Task06_Hometask_PremitiveInterfaces;

import java.util.Random;
import java.util.function.IntSupplier;

public class RandomNumber {

	public static void main(String[] args) {

		// create instance of Random

		Random random = new Random();

		// Define intsupplier to generate a random int below 5000
		IntSupplier randomint = () -> random.nextInt(5000);

		int randomnum = randomint.getAsInt();
		System.out.println("Random number below 5000 is: " + randomnum);

	}

}
