package Strings;

public class FindLongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="java is a programming language";
		String[] words=s.split(" ");
		
		String longest=" ";
		for(String w:words)
			if(w.length()>longest.length())
				longest=w;
		System.out.println(longest);

	}

}

