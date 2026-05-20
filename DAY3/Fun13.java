/*
53 Recursive sum of natural numbers
*/

import java.util.Scanner;

public class Fun13
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number");
		int n = sc.nextInt();

		int result = sum(n);

		System.out.println("Sum is: " + result);
	}

	public static int sum(int n)
	{
		if(n == 1)
		{
			return 1;
		}

		return n + sum(n - 1);
	}
}