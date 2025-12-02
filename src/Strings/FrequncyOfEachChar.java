package Strings;

import java.util.HashMap;
import java.util.Map;

public class FrequncyOfEachChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String str="musiccccaaass";
//		char[] arr=str.toCharArray();
//		Map<Character, Integer> count=new HashMap<Character, Integer>();
//		for(char chars:arr)
//		{
//			count.put(chars, count.getOrDefault(chars, 0)+1);
//		}
//
//		for(Map.Entry<Character, Integer> entry:count.entrySet())
//		{
//			System.out.println(entry.getKey() + " - " +entry.getValue());
//		}
		
		String s="stringgg";
		Map<Character,Integer> map=new HashMap<Character, Integer>();
		for(char c:s.toCharArray())
		map.put(c, map.getOrDefault(c, 0)+1);
		System.out.println(map);
		
		
	}

}

