/*
106 Triplet with given sum LC 15 
*/

import java.util.Scanner;
import java.util.Arrays;

public class Arr6
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array size");
		int n = sc.nextInt();

		int a[] = new int[n];

		System.out.println("Enter the array elements");

		for(int i = 0; i < n; i++)
		{
			a[i] = sc.nextInt();
		}

		
		Arrays.sort(a);

		System.out.println("Triplets are:");

		for(int i = 0; i < n - 2; i++)
		{
			int left = i + 1;
			int right = n - 1;

			while(left < right)
			{
				int sum = a[i] + a[left] + a[right];

				if(sum == 0)
				{
					System.out.println(a[i] + " " + a[left] + " " + a[right]);

					left++;
					right--;
				}
				else if(sum < 0)
				{
					left++;
				}
				else
				{
					right--;
				}
			}
		}
	}
}