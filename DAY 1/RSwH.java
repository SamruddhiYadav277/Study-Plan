/*
12. Replace Spaces with Hyphens (LC 1592 Inspired)
Given a string containing spaces, replace every space character with a hyphen (-) and return the
modified string.
Example: Input: "hello world" → Output: "hello-world"
*/
import java.util.Scanner;

public class RSwH 
{
    public static void main(String[] args) 
	{

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string 1:");
        String str = sc.nextLine();
		
		String result="";
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==' ')
			{
				result=result+"-";
			}
			else 
			{
                result = result + str.charAt(i);
            }
		}

        System.out.println("String is:");
        System.out.println(result);
    }
}