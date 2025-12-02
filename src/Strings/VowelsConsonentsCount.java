package Strings;

public class VowelsConsonentsCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       String s="java language".toLowerCase();
       int ccount=0,vcount=0;
       for(char ch : s.toCharArray())
       {
    	   if(ch>='a'&& ch<='z')
    	   {
    		   if("aeiou".indexOf(ch)!=-1)
                  vcount++;
                  else
                	  ccount++;
    	   }
       }
       System.out.println("Vowels:" +vcount +" consonents : " +ccount);
	}

}
