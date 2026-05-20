
/*
48 Function to check Armstrong number
*/

import java.util.Scanner;

public class Fun8
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number");
		int num = sc.nextInt();

		boolean result = isArmstrong(num);

		if(result)
		{
			System.out.println("Armstrong number");
		}
		else
		{
			System.out.println("Not Armstrong number");
		}
	}

	public static boolean isArmstrong(int num)
	{
		int original = num;
		int temp = num;
		int count = 0;

		// count digits
		while(temp > 0)
		{
			count++;
			temp = temp / 10;
		}

		temp = num;
		int sum = 0;

		
		while(temp > 0)
		{
			int digit = temp % 10;

			sum = sum + (int)Math.pow(digit, count);

			temp = temp / 10;
		}

		if(sum == original)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}