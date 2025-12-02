package Abstraction;



public class Rectangle extends Shape{

	

	@Override
	public void calculateArea() {
		System.out.println("Area of shape");
		
	}
	
	public static void main(String[] args) {
		
		Shape obj=new Rectangle();
		obj.calculateArea();

	}

}
