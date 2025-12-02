package Task01_Hometask_Lambda_Expressions;

public class PrintNumbersUsingLamda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable task = () ->
		{
			for(int i=1;i<=10;i++)
			{
				System.out.println(i);
				try {
					Thread.sleep(500);
				}
				catch (InterruptedException e) {
					// TODO: handle exception
					System.out.println("Thread was interrupted");
				}
			}
		};
		Thread thread= new Thread(task);
		thread.start();
		

	}

}
