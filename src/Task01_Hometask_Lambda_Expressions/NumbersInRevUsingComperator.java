package Task01_Hometask_Lambda_Expressions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class NumbersInRevUsingComperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> num= new ArrayList<Integer>();
		num.add(2);
		num.add(78);
		num.add(5);
		num.add(9);
		num.add(11);
		System.out.println(num);
		
		Comparator<Integer> reverseordercomparator = (a,b)->b-a;
		Collections.sort(num,reverseordercomparator);
		System.out.println(num);

	}

}
