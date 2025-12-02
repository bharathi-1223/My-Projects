package Java8_Task_08_Hometask_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FilterNonEmptyValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Optional<String>> namesOptional = Arrays.asList(Optional.of("John"), Optional.empty(), Optional.of("Jane"),
				Optional.empty());

		List<String> names = namesOptional.stream().filter(Optional::isPresent).map(Optional::get)
				.collect(Collectors.toList());

		System.out.println(names);

	}

}
