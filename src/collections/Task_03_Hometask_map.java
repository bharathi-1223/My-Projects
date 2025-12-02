package collections;

import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class Task_03_Hometask_map {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int n = scanner.nextInt();
		scanner.nextLine();

		TreeMap<String, String> phoneBook = new TreeMap<>();

		for (int i = 0; i < n; i++) {
			String name = scanner.nextLine();
			String phoneNumber = scanner.nextLine();
			phoneBook.put(name, phoneNumber);
		}

		while (scanner.hasNextLine()) {
			String query = scanner.nextLine();
			if (phoneBook.containsKey(query)) {
				System.out.println(query + "=" + phoneBook.get(query));
			} else {
				System.out.println("Not found");
			}
		}

		scanner.close();
	}
}
