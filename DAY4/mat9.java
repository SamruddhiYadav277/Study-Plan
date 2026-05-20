/*
69 Find largest element in matrix LC 2373 
*/
import java.util.*;
public class mat9
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the row and column numbrer:");
		int r= sc.nextInt();
		int c= sc.nextInt();
		int mat[][] = new int[r][c];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                mat[i][j] = sc.nextInt();
            }
        }

        int max = mat[0][0];

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                if(mat[i][j] > max)
                {
                    max = mat[i][j];
                }
            }
        }

        System.out.println("Largest element in matrix = " + max);
    }
}