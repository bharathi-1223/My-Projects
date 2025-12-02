package Java8_Task06_Hometask_PremitiveInterfaces;

import java.util.function.IntConsumer;

public class PerfectSquare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IntConsumer squareNumber= number->{
			int square= number*number;
			System.out.println("Square of " +number+ "is:" +square );
		};
		
		int[] numbers = {1,2,3,4,5,6};
		for(int number:numbers)
		{
			squareNumber.accept(number);
		}

	}

}
