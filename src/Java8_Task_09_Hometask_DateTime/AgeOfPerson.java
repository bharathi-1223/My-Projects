package Java8_Task_09_Hometask_DateTime;

import java.time.LocalDate;
import java.time.Period;
import java.util.function.Function;

public class AgeOfPerson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Function<LocalDate, Integer> calculateAge = birthDate -> {
			LocalDate today = LocalDate.now();
			return Period.between(birthDate, today).getYears();
		};

		// Example usage of the function
		LocalDate birthDate = LocalDate.of(1996, 8, 17);
		int age = calculateAge.apply(birthDate);
		System.out.println("Age: " + age);
	}

}
