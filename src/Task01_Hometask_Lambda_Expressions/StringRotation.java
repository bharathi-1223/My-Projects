package Task01_Hometask_Lambda_Expressions;

public class StringRotation {

	public static void main(String[] args) {
		String s1="abc";
		String s2="def";
		
		if(s1.length()!=s2.length())
		{
			System.out.println("Both string are not rotation to each other");
		}

		String concat=s1+s1;
		if(concat.contains(s2))
		{
			System.out.println(s1 + " " +s2 + " are rotation to each other " );
		}
		else
		{
			System.out.println(s1 + " " +s2 + " are rotation to each other " );
		}
	}

}
