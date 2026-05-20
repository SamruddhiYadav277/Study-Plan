/*
68 Find row sum —
*/
import java.util.Scanner;

public class mat7E
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int mat[][] = new int[r][c];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println("row sum:");

        for(int i = 0; i < r; i++)
        {
            int sum = 0;

            for(int j = 0; j < c; j++)
            {
                sum += mat[i][j];
            }

            System.out.println("row " + i + " sum = " + sum);
        }
    }
}