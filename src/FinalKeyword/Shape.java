package FinalKeyword;

public abstract class Shape {
	 
	final int b=20;
	
  public void display()
  {
	  System.out.println("This is display method");
	  System.out.println(b);
  }
	
     abstract public void calculateArea();
}
