/*
68 Find column sum —
*/
import java.util.Scanner;

public class mat8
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

        System.out.println("Column sum:");

        for(int j = 0; j < c; j++)
        {
            int sum = 0;

            for(int i = 0; i < r; i++)
            {
                sum += mat[i][j];
            }

            System.out.println("Column " + j + " sum = " + sum);
        }
    }
}