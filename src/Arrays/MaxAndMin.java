package Arrays;

public class MaxAndMin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,2,45,6,22};
		int max=arr[0], min=arr[0];
		for(int n : arr)
		{
			if(n>max) max=n;
			if(n<min) min=n;
		}
          System.out.println(max + " " + min);
	}

}
