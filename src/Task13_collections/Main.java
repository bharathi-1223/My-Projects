package Task13_collections;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		HashtableOpen8to16 hashtable = HashtableOpen8to16.getInstance();

		hashtable.insert(1, "Value1");
		hashtable.insert(2, "Value2");
		hashtable.insert(3, "Value3");

		System.out.println("Search key 1: " + hashtable.search(1));
		System.out.println("Search key 2: " + hashtable.search(2));

		hashtable.remove(2);
		System.out.println("Search key 2 after removal: " + hashtable.search(2));

		System.out.println("Size: " + hashtable.size());

		int[] keys = hashtable.keys();
		System.out.println("Keys: " + Arrays.toString(keys));
	}
}
