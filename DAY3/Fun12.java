/*
52 Recursive Fibonacci
LC 509
*/

import java.util.Scanner;

public class Fun12
{
	public static void main(String[] args)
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

		return fib(n - 1) + fib(n - 2);
	}
}