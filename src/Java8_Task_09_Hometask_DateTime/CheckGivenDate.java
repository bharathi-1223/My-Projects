package Java8_Task_09_Hometask_DateTime;

import java.time.LocalDate;
import java.util.function.Predicate;

public class CheckGivenDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate today=LocalDate.now();
		LocalDate yesterday = today.minusDays(1);
		LocalDate somday=LocalDate.of(2025, 1, 1);
		
		Predicate<LocalDate> isYesterday=date->date.equals(LocalDate.now().minusDays(1));
		System.out.println("Is Yesterday: " +isYesterday.test(yesterday));
		System.out.println("Is Yesterday: " +isYesterday.test(today));
		System.out.println("Is Yesterday: " +isYesterday.test(somday));



	}

}
