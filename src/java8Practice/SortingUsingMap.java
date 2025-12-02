package java8Practice;

import java.util.TreeMap;

public class SortingUsingMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer, String> map= new TreeMap<Integer, String>((i1,i2)->
		{
			if(i1>i2)
			{
				return -1;
			}
			else if(i1<i2)
			{
				return 1;
			}
			else
			{
				return 0;
			}
		});
		map.put(100, "abc");
		map.put(99, "yuio");
		map.put(89, "rtyui");
		System.out.println(map);

	}

}
