package Encapsulation;

public class Account {
	
	private int account_number=6543;
	private int account_balance=100;
	
	public void showdata() {
		System.out.println(account_number +" , " + account_balance);
		
	}

	public void deposit(int a) {
		if(a<0)
		{
			System.out.println("error");
		}else
		{
			account_balance=account_balance+a;
		}
	}
}




//Encapsulation: Encapsulation in java is a mechanism to wrap up variables(data) and methods(code) together into single unit
//it is process of hiding information details and protecting data and behavior of the object


//Data Hiding in java
//Data hiding in java is hiding the variables of a class from other classes
//it can only be accessed through the method of their current class
//it hides the implementation details from the users
//but more than data hiding it is meant for better management or grouping of related data
//To achieve a lesser degree of encapsulation in java you can use modifiers like "protected" or "public" with encapsulation

//Getter and setter in java
// getter and setter in java are two conventional methods used to retrieve and update values of a variable
//They are mainly used to create, modify, delete and view the variable values
//The setter method is used for updaing values and the getter method is used for reading or retrieving the values they are also known as an accessor and mutator

