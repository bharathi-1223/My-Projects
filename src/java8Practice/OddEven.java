package java8Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class OddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numbers= {1,2,3,4,5,6,7,8};
		
		List<Integer> evenlist=  new ArrayList<Integer>();
		List<Integer> oddlist=  new ArrayList<Integer>();
		
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]%2==0)
			{
				evenlist.add(numbers[i]);
			}
			else
			{
				oddlist.add(numbers[i]);
			}
		}
		System.out.println(evenlist);
		System.out.println(oddlist);
		
		

	}

}
