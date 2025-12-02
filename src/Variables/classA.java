package Variables;

public class classA {
	
	public static void main(String args[])
	{
//	static int a=1; // static variable
//	int data=99; // instance variable
//	void method() {
//		int b=90; // local variable
		
		classb obj=new classb();
		obj.age=11;
		obj.breed="maltese";
		obj.size="small";
		obj.color="white";
		System.out.println(obj.getInfo());
	}

}

