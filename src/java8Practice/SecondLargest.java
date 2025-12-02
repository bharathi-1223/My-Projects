package java8Practice;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list=Arrays.asList(1,5,6,9,2,22,55);
		
		Optional<Integer> secondLargest=list.stream().distinct().sorted((a,b)->b-a).skip(1).findFirst();
		if(secondLargest.isPresent())
		{
			System.out.println("second largest number: " +secondLargest);
		}
		else
		{
			System.out.println("There is no second largest");
		}
	}
	

}
