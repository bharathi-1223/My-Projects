package java8Practice;
import java.util.function.Function;

public class Predicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Function<String, String> test1 = str->str.toLowerCase();
		Function<String,String> test2=str->str.substring(0,4);
		//test1.andThen(test2).apply("JAVA");
		
		System.out.println(test1.andThen(test2).apply("JAVAISNICE"));
		
		System.out.println(test1.compose(test2).apply("JAVAISNICE"));
		
		
	}

}