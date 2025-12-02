package Collections;

import java.util.ArrayList;
import java.util.Scanner;

public class collections_01_Hometask_ArrayList {

	public static void main(String[] args) {
		try (// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			scanner.nextLine();
			ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

			for (int i = 0; i < n; i++) {
				int numIntegers = scanner.nextInt();
				ArrayList<Integer> line = new ArrayList<>();
				for (int j = 0; j < numIntegers; j++) {
					line.add(scanner.nextInt());
				}
				lines.add(line);
			}

			int q = scanner.nextInt();

			for (int i = 0; i < q; i++) {
				int x = scanner.nextInt();
				int y = scanner.nextInt();

				if (x > 0 && x <= lines.size() && y > 0 && y <= lines.get(x - 1).size()) {
					System.out.println(lines.get(x - 1).get(y - 1));
				} else {
					System.out.println("ERROR");
				}
			}
		}

	}


	}


