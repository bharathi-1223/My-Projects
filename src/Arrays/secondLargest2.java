package Arrays;

import java.util.Arrays;
import java.util.OptionalInt;

public class secondLargest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {12,22,34,1,35};
		OptionalInt secondHighest=Arrays.stream(arr).
				                         distinct().
				                         sorted().
				                         skip(arr.length-2).
				                         findFirst();
         System.out.println(secondHighest);
	}

}
