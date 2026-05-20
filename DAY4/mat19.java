/*
79 Interchange column of matrix —
*/
import java.util.Scanner;

public class mat19
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter rows and columns of first matrix");
		int r = sc.nextInt();
		int c = sc.nextInt();

		int a[][] = new int[r][c];

		System.out.println("Enter first matrix elements");

		for(int i = 0; i < r; i++)
		{
			for(int j = 0; j < c; j++)
			{
				a[i][j] = sc.nextInt();
			}
		}
        
		System.out.println("The matrix is:");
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
			int temp = a[i][0];
			a[i][0] = a[i][c-1];
			a[i][c-1] = temp;
		}
		
		System.out.println("Rows after Interchange matrix is:");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				System.out.print(a[i][j]);
			}
			System.out.println();
		}
	}
}