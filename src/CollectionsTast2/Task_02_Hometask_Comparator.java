package CollectionsTast2;

import java.util.*;

class Player {
	String name;
	int score;

	Player(String name, int score) {
		this.name = name;
		this.score = score;
	}
}

class Checker implements Comparator<Player> {
	@Override
	public int compare(Player a, Player b) {

		if (a.score != b.score) {
			return b.score - a.score;
		}

		return a.name.compareTo(b.name);
	}
}

public class Task_02_Hometask_Comparator {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n = scanner.nextInt();
		Player[] players = new Player[n];

		for (int i = 0; i < n; i++) {
			players[i] = new Player(scanner.next(), scanner.nextInt());
		}
		scanner.close();

		Arrays.sort(players, new Checker());

		for (Player player : players) {
			System.out.println(player.name + " " + player.score);
		}
	}
}
