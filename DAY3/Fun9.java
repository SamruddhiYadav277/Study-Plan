/*
49 Function to print Fibonacci series
*/

import java.util.Scanner;

public class Fun9
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number");
		int n = sc.nextInt();

		int result = fib(n);

		System.out.println("Fibonacci number is: " + result);
	}

	public static int fib(int n)
	{
		if(n == 0)
		{
			return 0;
		}

		if(n == 1)
		{
			return 1;
		}

		int a = 0;
		int b = 1;
		int c = 0;

		for(int i = 2; i <= n; i++)
		{
			c = a + b;

			a = b;

			b = c;
		}

		return b;
	}
}