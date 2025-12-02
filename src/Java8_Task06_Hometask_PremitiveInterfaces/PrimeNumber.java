package Java8_Task06_Hometask_PremitiveInterfaces;

import java.util.function.IntPredicate;

public class PrimeNumber {

	public static void main(String[] args) {
		IntPredicate isPrime = number->{
			if(number<1)
			{
				return false;
			}
			for(int i=2;i<=Math.sqrt(number);i++)
			{
				if(number%i==0)
				{
					return false;
				}
			}
			return true;
		};
		
		int[] numbers= {1,2,3,4,5,6,7,8,9};
		for(int number : numbers)
		{
			System.out.println(+number+ "is prime: " +isPrime.test(number));
		}

	}

}
