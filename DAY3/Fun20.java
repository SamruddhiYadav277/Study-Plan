/*
60 Recursive sum of digits
*/
import java.util.Scanner;

public class Fun20
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number");
		int n = sc.nextInt();

		int result = sum(n);

		System.out.println("Sum of digits is: " + result);
	}

	public static int sum(int n)
	{
		if(n == 0)
		{
			return 0;
		}

		return (n % 10) + sum(n / 10);
	}
}