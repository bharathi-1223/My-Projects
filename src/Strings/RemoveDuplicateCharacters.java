package Strings;

import java.time.chrono.IsoChronology;

public class RemoveDuplicateCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     String s ="java";
     
    String result =" ";
    for(int i=0;i<s.length();i++)
    {
       char current = s.charAt(i);
       boolean isDuplicate=false;
       
       
       for(int j=0;j<i;j++)
       {
    	   if(s.charAt(j)==current) {
    		   isDuplicate=true;
    	   break;
       }
       }
       if(!isDuplicate)
    	  result+=current;
    }
    
    System.out.println(s);
    System.out.println(result);
	}

}
