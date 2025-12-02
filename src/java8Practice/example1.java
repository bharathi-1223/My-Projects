package java8Practice;

import java.util.HashMap;
import java.util.Map;

public class example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s ="abc abc abc abc cdf cdf rfd";
		String[] arr= s.split(" ");
		Map<String , Integer> wordcount= new HashMap<String, Integer>();
		for(String c:arr)
		{
			wordcount.put(c, wordcount.getOrDefault(c,0)+1);
			
		}
 for(Map.Entry<String, Integer> entry :wordcount.entrySet())
 {
	 System.out.println(entry.getKey() + " " +entry.getValue());
 }
	}

}
