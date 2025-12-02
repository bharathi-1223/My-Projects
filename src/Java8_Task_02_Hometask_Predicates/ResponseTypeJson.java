package Java8_Task_02_Hometask_Predicates;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ResponseTypeJson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Response> responses = new ArrayList<>();
		responses.add(new Response("Bad Request1", 400, "JSON"));
		responses.add(new Response("OK", 200, "Success"));
		responses.add(new Response("Unauthorized", 401, "JSON"));
		responses.add(new Response("Not Found", 404, "Error"));
		responses.add(new Response("Internal Server Error", 500, "JSON"));
		responses.add(new Response("Bad Request2", 400, "Error"));

		Predicate<Response> isResponseTypeJSON = response -> "JSON".equalsIgnoreCase(response.getResponseType());

		responses.stream().filter(isResponseTypeJSON).forEach(System.out::println);
	}

}
