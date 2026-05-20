/*
77 Find diagonal sum LC 1572  
*/
import java.util.Scanner;

public class mat17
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
        
		System.out.println("The matrix is:");
		for(int i = 0; i < r1; i++)
		{
			for(int j = 0; j < c1; j++)
			{
			   
			     System.out.print(a[i][j] + " ");
				
			}
			System.out.println();
		}
		
		System.out.println("Diagonal sum of elements matrix is:");
		int sum=0;
		for(int i = 0; i < r1; i++)
		{
			for(int j = 0; j < c1; j++)
			{
			   if(i==j || i+j == c1 - 1)
			   {
			     sum=sum+a[i][j];
			   }
				
			}
			
		}
          System.out.println(sum);		
	}
}