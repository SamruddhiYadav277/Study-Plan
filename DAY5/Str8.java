/*
88 String to integer conversion LC 8
*/
import java.util.*;
public class Str8
{
	public static void main(String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the String");
		String s=sc.nextLine();
	
		
		int i=0;
		int sign=1;
		long num=0;
		
		
		while(i<s.length() && s.charAt(i)==' ')
		{
			i++;
		}
		
		
		if(i<s.length() && (s.charAt(i)=='-' || s.charAt(i)=='+'))
		{
			if(s.charAt(i)=='-')
			{
				sign=-1;
			}
			
			i++;
		}
		
		
		while(i<s.length() && Character.isDigit(s.charAt(i)))
		{
			int digit=s.charAt(i)-'0';
			
			num=num*10+digit;	
			i++;
		}
		
		System.out.println("Integer is "+(int)(sign*num));
	}
}