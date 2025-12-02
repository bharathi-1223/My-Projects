package java8Practice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=new ArrayList<>();
		l.add(2);
		l.add(4);
		l.add(5);
		l.add(8);
		l.add(99);
		l.add(1);
		l.add(33);
		System.out.println(l);
		List<Integer> l2=l.stream().filter((i)->i%2==0).collect(Collectors.toList());
		System.out.println(l2);
		l2.add(23);
		l2.stream().forEach(System.out::println);
	}

}
