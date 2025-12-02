package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Task6_HometaskAll {

	public static void main(String[] args) {

		// a) ArrayList
		List<String> arrayList = new ArrayList<>();
		arrayList.add("car");
		arrayList.add("aeroplane");
		arrayList.add("truck");
		arrayList.add("truck");
		
		System.out.println("ArrayList: " + arrayList);

		// b) LinkedList
		List<String> linkedList = new LinkedList<>();
		linkedList.add("pink");
		linkedList.add("green");
		linkedList.add("yellow");
		linkedList.add("yellow");
		System.out.println("LinkedList: " + linkedList);

		// c) HashMap
		Map<Integer, String> hashMap = new HashMap<>();
		hashMap.put(10,"city");
		hashMap.put(1, "name");
		hashMap.put(2, "phonenumber");
		hashMap.put(3, "city");
		hashMap.put(3, "city");
		hashMap.put(4, "city");
		System.out.println("HashMap: " + hashMap);

		// d) LinkedHashMap
		Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
		linkedHashMap.put(10, "city");
		linkedHashMap.put(1, "city");
		linkedHashMap.put(1, "Uno");
		linkedHashMap.put(2, "Dos");
		linkedHashMap.put(3, "Tres");
		System.out.println("LinkedHashMap: " + linkedHashMap);

		// e) HashSet
		Set<String> hashSet = new HashSet<>();
		hashSet.add("orange");
		hashSet.add("yellow");
		hashSet.add("red");
		hashSet.add("red");
		System.out.println("HashSet: " + hashSet);

		// f) LinkedHashSet
		Set<String> linkedHashSet = new LinkedHashSet<>();
		linkedHashSet.add("name");
		linkedHashSet.add("apple");
		linkedHashSet.add("name");
		linkedHashSet.add("city");
		linkedHashSet.add("pincode");
		System.out.println("LinkedHashSet: " + linkedHashSet);

		// g) TreeSet
		Set<String> treeSet = new TreeSet<>();
		treeSet.add("tiger");
		treeSet.add("dog");
		treeSet.add("dog");
		treeSet.add("monkey");
		System.out.println("TreeSet: " + treeSet);

		// h) TreeMap
		Map<Integer, String> treeMap = new TreeMap<>();
		treeMap.put(3, "Three");
		treeMap.put(1, "One");
		treeMap.put(1, "One");
		treeMap.put(2, "Two");
		System.out.println("TreeMap: " + treeMap);
	}
}
