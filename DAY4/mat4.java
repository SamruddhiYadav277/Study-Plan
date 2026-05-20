/*
64 Transpose a matrix LC 867 
*/
import java.util.Scanner;

public class mat4
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter rows and columns of first matrix");
		int r1 = sc.nextInt();
		int c1 = sc.nextInt();

		int a[][] = new int[r1][c1];

		System.out.println("Enter first matrix elements");

		for(int i = 0; i < r1; i++)
		{
			for(int j = 0; j < c1; j++)
			{
				a[i][j] = sc.nextInt();
			}
		}
        int transpose[][]=new int[c1][r1];
		
		for(int i = 0; i < r1; i++)
		{
			for(int j = 0; j < c1; j++)
			{
				transpose[j][i]=a[i][j];
			}
		}
		
		System.out.println("Transpose of matrix is:");
		for(int i = 0; i < transpose.length; i++)
		{
			for(int j = 0; j < transpose[i].length; j++)
			{
				System.out.print(transpose[i][j]+" ");
				
			}
			System.out.println();
		}
		
	}
}