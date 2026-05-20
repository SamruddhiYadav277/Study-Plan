/*
10.Valid Parenthesis LC 20
*/
import java.util.Scanner;

public class Str10
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the string");
		String s = sc.nextLine();

		while(s.contains("()") || s.contains("{}") || s.contains("[]"))
		{
			s = s.replace("()", "");
			s = s.replace("{}", "");
			s = s.replace("[]", "");
		}

		if(s.length() == 0)
		{
			System.out.println("Valid Parenthesis");
		}
		else
		{
			System.out.println("Invalid Parenthesis");
		}
	}
}