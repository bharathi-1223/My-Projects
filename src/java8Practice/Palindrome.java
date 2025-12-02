package java8Practice;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="sos";
		String rev= new StringBuilder().reverse().toString();
		if(s.equals(rev))
		{
			System.out.println("palindrome");
		}
	}

}
