package Strings;

import java.util.HashMap;
import java.util.Map;

public class FrequncyOfWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String str= "music is my favorite and music and";
//		String[] arr=str.split(" ");
//		Map<String,Integer> count=new HashMap<String,Integer>();
//		for(String words:arr)
//		{
//	       count.put(words, count.getOrDefault(words, 0)+1);
//		}
//
//		for(Map.Entry<String, Integer> entry:count.entrySet())
//		{
//			System.out.println(entry.getKey() + " - " + entry.getValue());
//			
//		}
		
		String s="music is my fav and singing is my fav ";
		String[] str=s.split(" ");
		Map<String,Integer> map=new HashMap<String, Integer>();
		for(String words:str)
		{
			map.put(words, map.getOrDefault(words, 0)+1);
			
		}
		System.out.println(map);
	}

}
