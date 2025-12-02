package Java8_Task_09_Hometask_DateTime;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.function.Supplier;

public class DateOfNextThursday {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Supplier to get the date for the next Thursday
		Supplier<LocalDate> nextThursdaySupplier = () -> {
			LocalDate today = LocalDate.now();
			int daysUntilNextThursday = DayOfWeek.THURSDAY.getValue() - today.getDayOfWeek().getValue();
			if (daysUntilNextThursday <= 0) {
				daysUntilNextThursday += 7;
			}
			return today.plusDays(daysUntilNextThursday);
		};

		// Example usage of the supplier
		LocalDate nextThursday = nextThursdaySupplier.get();
		System.out.println("Next Thursday's date: " + nextThursday);
	}

}
