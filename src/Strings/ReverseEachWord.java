package Strings;

public class ReverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="java is fun";
		String[] words=s.split(" ");
		StringBuilder result= new StringBuilder();
		for(String w:words)
		{
			result.append(new StringBuilder(w).reverse()).append(" ");
		}
		System.out.println(result.toString().trim());
	}

}
