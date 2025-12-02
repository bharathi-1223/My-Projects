package Arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int[] arr= {3,45,44,2,1};
Arrays.sort(arr);

int n=arr.length;
int largest=arr[n-1];
int secondLargest=Integer.MIN_VALUE;

for(int i=n-2;i>=0;i--)
{
	if(arr[i]<largest) {
		secondLargest=arr[i];
	break;
}
}

if(secondLargest==Integer.MIN_VALUE)
	System.out.println("No second largest element");
else
	System.out.println("second largest : " +secondLargest);
}
}