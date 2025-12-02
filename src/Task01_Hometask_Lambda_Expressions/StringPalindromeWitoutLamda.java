package Task01_Hometask_Lambda_Expressions;

public class StringPalindromeWitoutLamda {

	public static void main(String[] args) {
		String s="sos";
		String s1=s.toLowerCase();
		String rev=new StringBuilder(s1).reverse().toString();
		boolean isPalindrome =s.equals(rev);
		System.out.println(isPalindrome+ "Palindrome: " +rev);
		
		// TODO Auto-generated method stub

	}

}
