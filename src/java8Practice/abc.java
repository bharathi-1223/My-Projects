package java8Practice;

import java.util.HashMap;
import java.util.Map;

public class abc {
	public static void main(String args[])
	{
	
	
	String s="abd abc abc dct ftg";
	String[] arr = s.split(" ");
	Map<String, Integer> count=new HashMap<String, Integer>();
	for(String words:arr)
	{
		count.put(words, count.getOrDefault(words, 0)+1);
	}
	
	for(Map.Entry<String, Integer> entry:count.entrySet())
	{
		System.out.println(entry.getKey() + "-" +entry.getValue());
	}
}
}


