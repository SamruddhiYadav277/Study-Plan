/*
50 Function returning largest of three numbers
*/

import java.util.Scanner;

public class Fun10
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter 1st number");
		int a = sc.nextInt();

		System.out.println("Enter 2nd number");
		int b = sc.nextInt();

		System.out.println("Enter 3rd number");
		int c = sc.nextInt();

		int result = large(a,b,c);

		System.out.println("Largest number is: " + result);
	}

	public static int large(int a,int b,int c)
	{
		if(a>b && a>c)
		{
			return a;
		}
		else if(b>a && b>c)
		{
			return b;
		}
		else
		{
			return c;
		}
	}
}