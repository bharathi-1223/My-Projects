package Java8_Task_08_Hometask_Streams;

interface MathOperation {
	int operate(int a, int b);
}

public class Multiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MathOperation multiplication = (a, b) -> a * b;

		int result = multiplication.operate(5, 10);
		System.out.println("Multiplication :" + result);

	}

}
