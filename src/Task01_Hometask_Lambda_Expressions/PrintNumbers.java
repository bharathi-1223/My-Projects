package Task01_Hometask_Lambda_Expressions;

public class PrintNumbers implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<=10;i++)
		{
			System.out.println(i);
			try {
				Thread.sleep(500);
			}
			catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.out.println("Thread was interrupted");
				// TODO: handle exception
			}
		}
		// TODO Auto-generated method stub
		
	}
	public static void main(String[] args) {
		PrintNumbers num= new PrintNumbers();
		Thread thread= new Thread(num);
		thread.start();
		

	}

}
