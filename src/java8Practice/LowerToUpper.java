package java8Practice;

import java.util.function.Function;

public class LowerToUpper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Function<String, String> toggleCase=(input) ->
		{
			StringBuilder result= new StringBuilder();
			for(char ch: input.toCharArray())
			{
				if(Character.isLowerCase(ch))
				{
					result.append(Character.toUpperCase(ch));
				}
				else if(Character.isUpperCase(ch))
				{
				
					result.append(Character.toLowerCase(ch));
				}
				else
				{
					result.append(ch);
				}
				}
			return result.toString();
		};
			
			String original ="Hello WoRld";
			String toggoled=toggleCase.apply(original);
			System.out.println("original: " +original);
			System.out.println("toggled: " +toggoled);
		}
	}

			
		