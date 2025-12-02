package coreJava_Task_01_Hometask_Variables;

abstract class Account {
	protected String accountNumber;
	protected double balance;

	public Account(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Amount deposited in the account and total balance in the account:" + balance);
		} else {
			System.out.println("Invalid deposite amount");
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance = balance - amount;
			System.out.println("Total amount after withdrawn:" + balance);
		}
	}

	public void checkBalance() {
		System.out.println("Blalance in the accountnumber is:" + accountNumber + "is: " + balance);
	}
}

class SavingsAccount extends Account {
	double interest;

	public SavingsAccount(String accountNumber, double balance, double interest) {
		super(accountNumber, balance);
		this.interest = interest;
	}

	public void caluculateinterest() {
		double totalinterest = balance * interest / 100;
		System.out.println("Total interest is:" + totalinterest);
	}
	// TODO Auto-generated constructor stub
}

class CheckingAccount extends Account {

	private double interest;

	public CheckingAccount(String accountNumber, double balance, double interest) {
		super(accountNumber, balance);
		this.interest = interest;
		// TODO Auto-generated constructor stub
	}

	public void caluculateinterest() {
		double totalinterest = balance * interest / 100;
		System.out.println("Total interest is:" + totalinterest);
	}
}

public class BankManagementSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account SaveAcc = new SavingsAccount("3456", 7000, 10);
		SaveAcc.deposit(100);
		SaveAcc.checkBalance();
		SaveAcc.withdraw(1000);
		((SavingsAccount) SaveAcc).caluculateinterest();

		Account CheckAcc = new CheckingAccount("1234", 9000, 10);
		CheckAcc.deposit(200);
		CheckAcc.withdraw(100);
		CheckAcc.checkBalance();
		((CheckingAccount) CheckAcc).caluculateinterest();

	}

}
