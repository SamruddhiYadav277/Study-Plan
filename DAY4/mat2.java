/*
62 Subtract two matrices —
*/
import java.util.Scanner;

public class mat2
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the first (3*3) Matrix");
		int a[][] = new int[3][3];

		for(int i = 0; i < a.length; i++)
		{
			for(int j = 0; j < a[i].length; j++)
			{
				a[i][j] = sc.nextInt();
			}
		}

		System.out.println("Enter the second (3*3) Matrix");
		int b[][] = new int[3][3];

		for(int i = 0; i < b.length; i++)
		{
			for(int j = 0; j < b[i].length; j++)
			{
				b[i][j] = sc.nextInt();
			}
		}

		int sub[][] = new int[3][3];

		for(int i = 0; i < a.length; i++)
		{
			for(int j = 0; j < a[i].length; j++)
			{
				sub[i][j] = a[i][j] - b[i][j];
			}
		}

		System.out.println("Substraction of matrix 1 and 2 is");

		for(int i = 0; i < sub.length; i++)
		{
			for(int j = 0; j < sub[i].length; j++)
			{
				System.out.print(sub[i][j] + " ");
			}
			System.out.println();
		}
	}
}

