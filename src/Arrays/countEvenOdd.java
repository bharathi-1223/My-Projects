package Arrays;

public class countEvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,3,5,6,7};
		int even=0,odd=0;
		for(int n:arr)
			if(n%2==0)
				even++;
			else
				odd++;
       System.out.println("Even : " +even +" odd : " +odd);
	}

}
