package Task01_Hometask_Lambda_Expressions;

import java.util.Map;
import java.util.TreeMap;

public class NumSortDecTreeMapLamda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<Integer, String> map= new TreeMap<>((a,b)->b-a);
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "three");
		map.put(4, "four");
		map.put(5, "five");
		map.put(6, "six");
		
		System.out.println(map);
		
	}

}
