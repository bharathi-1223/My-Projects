package java8Practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sorting {

	public static void main(String[] args)
	{
		List<Integer> l=new ArrayList<>();
		l.add(2);
		l.add(4);
		l.add(5);
		l.add(8);
		l.add(99);
		l.add(1);
		l.add(33);
		System.out.println(l);
		Collections.sort(l);
		System.out.println("After sorting:" +l);
		
		Comparator<Integer> comparator= (a,b)->(b-a);
		Collections.sort(l, comparator);
		System.out.println("sorting using comparator: " +l);
	}
}
