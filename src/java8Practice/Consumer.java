package java8Practice;

import java.util.function.IntPredicate;

public class Consumer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		IntPredicate predicate=i->
		{
			return i>10;
		};
		
		System.out.println(predicate.test(100));

	}

}
