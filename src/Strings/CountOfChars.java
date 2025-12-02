package Strings;

public class CountOfChars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="apple";
		char ch='a';
		int count=0;
		for(int i=0;i<s.length();i++)
			if(s.charAt(i)==ch)
				count++;
		System.out.println(ch +" -  " +count);

	}

}
