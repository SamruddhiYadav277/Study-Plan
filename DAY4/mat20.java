/*
80 Count even and odd numbers in 
matrix
*/
import java.util.Scanner;
public class mat20
{
	public static void main(String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Row and column size");
		int r=sc.nextInt();
		int c=sc.nextInt();
		int a[][]=new int[r][c];
		System.out.println("Enter the elements in matrix");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("The matrix is");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		int evencount=0;
		int oddcount=0;
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				if(a[i][j]%2==0)
				{
					evencount++;
				}
				else
				{
					oddcount++;
				}
			}
		}
		System.out.println("Even Count is :"+ evencount);
		System.out.println("Odd Count is :"+ oddcount);
	}
}