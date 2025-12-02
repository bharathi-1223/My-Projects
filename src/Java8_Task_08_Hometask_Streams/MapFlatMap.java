package Java8_Task_08_Hometask_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapFlatMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> sentences = Arrays.asList("My name", "education is important", "map and flatMap");

		List<String[]> wordsUsingMap = sentences.stream().map(sentence -> sentence.split(" "))
				.collect(Collectors.toList());

		System.out.println("Using map:");
		wordsUsingMap.forEach(array -> System.out.println(Arrays.toString(array)));

		List<String> wordsUsingFlatMap = sentences.stream().flatMap(sentence -> Arrays.stream(sentence.split(" ")))
				.collect(Collectors.toList());

		System.out.println("Using flatMap:");
		wordsUsingFlatMap.forEach(System.out::println);
	}
}
