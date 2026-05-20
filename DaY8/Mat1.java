/*
141 Rotate matrix 90 degrees LC 48 
*/

import java.util.Scanner;

public class Mat1
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of rows");
		int r = sc.nextInt();

		System.out.println("Enter number of columns");
		int c = sc.nextInt();

		int a[][] = new int[r][c];

		System.out.println("Enter matrix elements");
		for(int i = 0; i < r; i++)
		{
			for(int j = 0; j < c; j++)
			{
				a[i][j] = sc.nextInt();
			}
		}

		System.out.println("Original Matrix");
		for(int i = 0; i < r; i++)
		{
			for(int j = 0; j < c; j++)
			{
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}

		
		for(int i = 0; i < r; i++)
		{
			for(int j = i + 1; j < c; j++)
			{
				int temp = a[i][j];
				a[i][j] = a[j][i];
				a[j][i] = temp;
			}
		}

		
		for(int i = 0; i < r; i++)
		{
			int start = 0;
			int end = c - 1;

			while(start < end)
			{
				int temp = a[i][start];
				a[i][start] = a[i][end];
				a[i][end] = temp;

				start++;
				end--;
			}
		}

		System.out.println("Matrix after 90 degree rotation");
		for(int i = 0; i < r; i++)
		{
			for(int j = 0; j < c; j++)
			{
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}
}
	