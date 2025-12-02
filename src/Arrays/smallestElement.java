package Arrays;

public class smallestElement {

	public static void main(String[] args) {
		int[] arr= {3,45,6,13,9};
		int min=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println(min);
	}

}
