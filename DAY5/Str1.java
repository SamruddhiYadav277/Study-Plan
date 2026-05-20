/*
81 String compression LC 443
*/

import java.util.*;

public class Str1
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String");
		String str=sc.nextLine();
		String ans="";

		for(int i = 0; i< str.length(); i++)
		{
			char ch = str.charAt(i);
			int count = 0;
			while(i < str.length() && str.charAt(i) == ch)
			{
				count++;
				i++;
			}

			i--;

			ans = ans + ch + count;
		}
		System.out.println(ans);
		System.out.println("Length is:"+ans.length());
	}
}