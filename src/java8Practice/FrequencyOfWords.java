package java8Practice;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="abc abc abc crdf crdf bn bn abc";
		String[] words=s.split(" ");
		Map<String, Integer> wordCount= new HashMap<String, Integer>();
		for(String word : words)
		{
			wordCount.put(word, wordCount.getOrDefault(word, 0)+1);
		}
		for(Map.Entry<String, Integer> entry:wordCount.entrySet())
		{
			System.out.println(entry.getKey() + entry.getValue());
		}

	}

}

