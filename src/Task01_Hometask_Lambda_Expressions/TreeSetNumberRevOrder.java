package Task01_Hometask_Lambda_Expressions;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetNumberRevOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<Integer> numbers= new TreeSet<>(Comparator.reverseOrder());
		
		numbers.add(2);
		numbers.add(9);
		numbers.add(33);
		numbers.add(22);
		numbers.add(90);
		System.out.print("Sorted in reverse order: " +numbers);

	}

}
