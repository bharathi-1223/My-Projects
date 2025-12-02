package Task12_collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class SocialNetwork {
	private HashMap<String, HashSet<String>> userFriends;

	public SocialNetwork() {
		userFriends = new HashMap<>();
	}

	public void addUser(String user) {
		userFriends.putIfAbsent(user, new HashSet<>());
	}

	public void addFriend(String user, String friend) {
		userFriends.putIfAbsent(user, new HashSet<>());
		userFriends.putIfAbsent(friend, new HashSet<>());
		userFriends.get(user).add(friend);
		userFriends.get(friend).add(user);
	}

	public void removeFriend(String user, String friend) {
		if (userFriends.containsKey(user) && userFriends.containsKey(friend)) {
			userFriends.get(user).remove(friend);
			userFriends.get(friend).remove(user);
		}
	}

	public Set<String> getFriends(String user) {
		return userFriends.getOrDefault(user, new HashSet<>());
	}

	public Set<String> suggestMutualFriends(String user1, String user2) {
		Set<String> mutualFriends = new HashSet<>();
		if (userFriends.containsKey(user1) && userFriends.containsKey(user2)) {
			Set<String> friendsOfUser1 = userFriends.get(user1);
			Set<String> friendsOfUser2 = userFriends.get(user2);
			for (String friend : friendsOfUser1) {
				if (friendsOfUser2.contains(friend)) {
					mutualFriends.add(friend);
				}
			}
		}
		return mutualFriends;
	}

	public void displayTotalFriends() {
		for (String user : userFriends.keySet()) {
			System.out.println(user + " has " + userFriends.get(user).size() + " friends.");
		}
	}

	public static void main(String[] args) {
		SocialNetwork network = new SocialNetwork();

        network.addFriend("Alice", "Bob");
        network.addFriend("Bob", "Charlie");

        // Displaying friends
        System.out.println("Alice's friends: " + network.getFriends("Alice"));
        System.out.println("Bob's friends: " + network.getFriends("Bob"));
        System.out.println("Charlie's friends: " + network.getFriends("Charlie"));

        // Suggesting mutual friends
        System.out.println("Mutual friends between Alice and Bob: " + network.suggestMutualFriends("Alice", "Bob"));
        System.out.println("Mutual friends between Alice and Charlie: " + network.suggestMutualFriends("Alice", "Charlie"));

        // Displaying total number of friends for each user
        network.displayTotalFriends();

        // Removing a friend
        network.removeFriend("Alice", "Bob");
        System.out.println("Alice's friends after removing Bob: " + network.getFriends("Alice"));
        System.out.println("Bob's friends after removing Alice: " + network.getFriends("Bob"));
    }

}
