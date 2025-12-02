package Strings;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    String s="sos";
    String rev= new StringBuilder(s).reverse().toString();
    if(s.equals(rev))
    {
    	System.out.println("Palindrome");
    }
    else
    {
    	System.out.println("Not Palindrome");
    }
	}

}
