package collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Task_05_Hometask_TreeMap {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int T = scanner.nextInt();
		scanner.nextLine();

		for (int t = 0; t < T; t++) {
			int Q = scanner.nextInt();
			scanner.nextLine();

			TreeMap<Integer, Integer> map = new TreeMap<>();
			List<String> results = new ArrayList<>();

			for (int q = 0; q < Q; q++) {
				String query = scanner.next();

				switch (query) {
				case "a":
					int key = scanner.nextInt();
					int value = scanner.nextInt();
					map.put(key, value);
					break;
				case "b":
					key = scanner.nextInt();
					if (map.containsKey(key)) {
						results.add(String.valueOf(map.get(key)));
					} else {
						results.add("-1");
					}
					break;
				case "c":
					results.add(String.valueOf(map.size()));
					break;
				case "d":
					key = scanner.nextInt();
					map.remove(key);
					break;
				case "e":
					StringBuilder sb = new StringBuilder();
					for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
						sb.append(entry.getKey()).append("=").append(entry.getValue()).append(" ");
					}
					results.add(sb.toString().trim());
					break;
				}
			}

			for (String result : results) {
				System.out.print(result + " ");
			}
			System.out.println();
		}

		scanner.close();
	}
}
