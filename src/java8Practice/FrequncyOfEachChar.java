package java8Practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FrequncyOfEachChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="aaacccrrrroooopph";
		char[] arr=s.toCharArray();
		Map<Character, Integer> count= new HashMap<Character, Integer>();
		for(char ch:arr)
		{
			count.put(ch, count.getOrDefault(ch, 0)+1);
		}
		for(Map.Entry<Character, Integer> entry: count.entrySet())
		{
			System.out.println(entry.getKey() + " - " +entry.getValue());
		}
	}

}
