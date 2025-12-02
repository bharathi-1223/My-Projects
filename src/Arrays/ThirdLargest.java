package Arrays;

import java.util.Arrays;

public class ThirdLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {1,2,3,4,5};
		Arrays.sort(a);
		System.out.println(a[a.length-3]);

	}

}
