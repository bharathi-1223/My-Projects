package Strings;

public class FirstLetterToUpper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String str="java programming language";
        String[] words=str.split(" ");
        StringBuilder sb= new StringBuilder();
        for(String w:words)
        {
        	sb.append(Character.toUpperCase(w.charAt(0)))
        	.append(w.substring(1))
        	.append(" ");
        }
        
        System.out.println(sb.toString().trim());
	}

}
