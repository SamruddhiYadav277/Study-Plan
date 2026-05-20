/*
76 Print matrix in wave form
*/
import java.util.Scanner;

public class mat16
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter row and column size");
		int r = sc.nextInt();
		int c = sc.nextInt();

		int mat[][] = new int[r][c];

		System.out.println("Enter matrix elements");

		for(int i = 0; i < r; i++)
		{
			for(int j = 0; j < c; j++)
			{
				mat[i][j] = sc.nextInt();
			}
		}

		System.out.println("Wave form matrix is");

		for(int j = 0; j < c; j++)
		{
			if(j % 2 == 0)
			{
				for(int i = 0; i < r; i++)
				{
					System.out.print(mat[i][j] + " ");
				}
			}
			else
			{
				for(int i = r - 1; i >= 0; i--)
				{
					System.out.print(mat[i][j] + " ");
				}
			}
		}
	}
}