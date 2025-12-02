package java8Practice;

import java.util.HashMap;
import java.util.Map;

public class frequencyOfElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr= {2,3,4,4,5,6,6,7};
		Map<Integer,Integer> count= new HashMap<Integer, Integer>();
		for(int num :arr)
		{
			count.put(num, count.getOrDefault(num, 0)+1);
		}
		
		for(Map.Entry<Integer, Integer> entry:count.entrySet())
		{
			System.out.println(entry.getKey()+" - " + entry.getValue());
		}
	}

}
// 