package Java8_Task_08_Hometask_Streams;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class NoOfDays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Get today date
		LocalDate today = LocalDate.now();

		// get the new year's day of the next year
		LocalDate newyear = LocalDate.of(today.getYear() + 1, 1, 1);

		// no.of days between today and new year's day
		long daysUntilNewYear = ChronoUnit.DAYS.between(today, newyear);

		System.out.println("Number of days until new year's day: " + daysUntilNewYear);

	}

}
