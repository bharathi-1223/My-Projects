package Encapsulation;

public class GetterAndSetter {
	
	private int account_num;
	private int account_bal;
	
	//getter method
	
	public int getBalance()
	{
		return this.account_bal;
		
	}
	
	//setter method
	
	public void setNumber(int num)
	{
		this.account_num=num;
	}

	
}
