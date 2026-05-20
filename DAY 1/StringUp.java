/*
5. Convert Lowercase to Uppercase (No LeetCode)
Given a string containing lowercase letters, convert all characters into uppercase and return the
updated string.
Example: Input: "world" → Output: "WORLD"
*/
import java.util.Scanner;
public class StringUp
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter the String ");
		String str= sc.nextLine();
		String result = "";
		for(int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			if(ch>='a' && ch<='z')
			{
				ch = (char)(ch - 32);
			}
			result=result+ch;
		}
		System.out.println(result);
	}
}