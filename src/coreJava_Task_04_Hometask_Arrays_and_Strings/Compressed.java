package coreJava_Task_04_Hometask_Arrays_and_Strings;

public class Compressed {

	public static void main(String[] args) {
		
		String s="aabbbccckkkk";
		StringBuilder compressed= new StringBuilder();
		int count=1;
		for(int i=0;i<s.length();i++)
		{
			if(i+1<s.length()&&s.charAt(i)==s.charAt(i+1))
			{
				count++;
			}
			else
			{
				compressed.append(s.charAt(i));
				compressed.append(count);
				count=1;
			}
		}
		System.out.println(compressed.length()<s.length()?compressed:s);
	}

}
