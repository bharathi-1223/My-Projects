package Task01_Hometask_Lambda_Expressions;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetNumberRevOrderLamda {
	public static void main(String args[]) {
		Set<Integer> numbers = new TreeSet<>((a,b) -> b-a);
		numbers.add(9);
		numbers.add(2);
		numbers.add(900);
		numbers.add(33);
		numbers.add(22);
		numbers.add(90);
		System.out.print("Sorted in reverse order: " +numbers);
	}

}
