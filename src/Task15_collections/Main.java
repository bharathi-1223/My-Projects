package Task15_collections;

public class Main {
	public static void main(String[] args) {
		NewPostOfficeManagementImpl management = new NewPostOfficeManagementImpl();

		management.addBox(new Box("user1", "user2", 10.5, 2.3, 100.0, "CityA", "Office1"));
		management.addBox(new Box("user3", "user4", 5.2, 1.1, 50.0, "CityB", "Office2"));
		management.addBox(new Box("user5", "user6", 7.8, 3.4, 75.0, "CityC", "Office3"));

		System.out.println(management.getBoxById(1));
		System.out.println(management.getDescSortedBoxesByWeight());

		System.out.println(management.getAscSortedBoxesByCost());

		System.out.println(management.getBoxesByRecipient("user2"));
	}
}