/*
109 Bubble sort LC 912 
*/
import java.util.Scanner;

public class Arr9
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter array size");
		int n = sc.nextInt();

		int a[] = new int[n];

		System.out.println("Enter array elements");

		for(int i = 0; i < n; i++)
		{
			a[i] = sc.nextInt();
		}

		
		for(int i = 0; i < n - 1; i++)
		{
			for(int j = 0; j < n - 1 - i; j++)
			{
				if(a[j] > a[j + 1])
				{
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}
			}
		}

		System.out.println("Sorted array is");

		for(int i = 0; i < n; i++)
		{
			System.out.print(a[i] + " ");
		}
	}
}