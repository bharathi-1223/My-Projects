package Java8_Task_09_Hometask_DateTime;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.function.Supplier;

public class CurrentTimeEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Supplier<ZonedDateTime> currentTimeInESTSupplier = () -> ZonedDateTime.now(ZoneId.of("America/New_York"));

        // Example usage of the supplier
        ZonedDateTime currentTimeInEST = currentTimeInESTSupplier.get();
        System.out.println("Current time in EST: " + currentTimeInEST);
    }

	}


