package Arrays;

import java.util.HashMap;
import java.util.Map;

public class frequencyOfEachElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
//		int[] arr= {2,3,4,4,4,5};
//		Map<Integer,Integer> count=new HashMap<Integer, Integer>();
//		for(int num: arr)
//		{
//			count.put(num, count.getOrDefault(num, 0)+1);
//		}
//
//		for(Map.Entry<Integer, Integer> entry:count.entrySet())
//		{
//			System.out.println(entry.getKey() +" - " + entry.getValue());
//		}
		
		int[] arr= {3,3,3,4,5,6};
		Map<Integer,Integer> map=new HashMap<Integer, Integer>();
		for(int e:arr) {
		map.put(e,map.getOrDefault(e, 0)+1);
	}
		
		System.out.println(map);

}
}




