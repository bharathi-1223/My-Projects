package Task9_collections;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NewPostOfficeStorage storage = new NewPostOfficeStorageImpl();

		Box box1 = new Box("Alice", "Bob", 2.5, 3.0, new BigDecimal("100.00"), "CityA", 1);
		Box box2 = new Box("Charlie", "Dave", 1.0, 1.5, new BigDecimal("50.00"), "CityB", 2);
		Box box3 = new Box("Eve", "Frank", 3.0, 2.0, new BigDecimal("150.00"), "CityC", 3);

		storage.acceptBox(box1);

		List<Box> boxes = new ArrayList<>();
		boxes.add(box2);
		boxes.add(box3);
		storage.acceptAllBoxes(boxes);

		List<Box> lightBoxes = storage.getAllWeightLessThan(2.0);
		System.out.println("Boxes with weight less than 2.0: " + lightBoxes);

		List<Box> expensiveBoxes = storage.getAllCostGreaterThan(new BigDecimal("75.00"));
		System.out.println("Boxes with cost greater than 75.00: " + expensiveBoxes);

		List<Box> largeVolumeBoxes = storage.getAllVolumeGreaterOrEqual(2.0);
		System.out.println("Boxes with volume greater or equal to 2.0: " + largeVolumeBoxes);

		List<Box> cityABoxes = storage.searchBoxes(box -> "CityA".equals(box.getCity()));
		System.out.println("Boxes in CityA: " + cityABoxes);

		storage.updateOfficeNumber(box -> "CityB".equals(box.getCity()), 5);
		System.out.println("Updated boxes: " + storage.searchBoxes(box -> "CityB".equals(box.getCity())));

		List<Box> carriedOutBoxes = storage.carryOutBoxes(box -> box.getWeight() > 2.0);
		System.out.println("Carried out boxes: " + carriedOutBoxes);

		System.out.println("Remaining boxes in storage: " + storage.searchBoxes(box -> true));
	}
}
