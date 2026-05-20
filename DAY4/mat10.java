/*
70 Find smallest element in matrix LC 378 
*/
import java.util.*;
public class mat10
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

        int min = mat[0][0];

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                if(mat[i][j] < min)
                {
                   min = mat[i][j];
                }
            }
        }

        System.out.println("Smallest element in matrix = " + min);
    }
}