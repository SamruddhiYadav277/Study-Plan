/*
54 Recursive power calculation 
*/

import java.util.Scanner;

public class Fun14
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number");
		int n = sc.nextInt();
		System.out.println("Enter power");
		int p = sc.nextInt();

		int result = pow(n,p);

		System.out.println("power is: " + result);
	}

	public static int pow(int n,int p)
	{
		if(p == 0)
		{
			return 1;
		}

		return n * pow(n , p-1);
	}
}