package FinalKeyword;

public class Rectangle extends Shape{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
      Rectangle obj = new Rectangle();
      obj.display();
      //obj.b=200;
	}

	@Override
	public void calculateArea() {
		// TODO Auto-generated method stub
		
	}

}


//final keyword in java:
// The final keyword applies to classes, methods, and variables.
//The meaning of final varies from context to context but the essential idea is the same
//1. A final class cannot be inherited
// 2. A final variable becomes a constant and its value cannot be changed
//3.A final method cannot be overridden and this is done for security reasons and these methods are used for optimization

