/*
66 Print boundary elements
*/

import java.util.*;

public class mat6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] mat = new int[r][c];

        System.out.println("Enter matrix elements:");
        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println("Boundary elements:");

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
               n
                if(i == 0 || j == 0 || i == r - 1 || j == c - 1)
                {
                    System.out.print(mat[i][j] + "\t");
                }
                else
                {
                    System.out.print("\t");
                }
            }

            System.out.println();
        }
    }
}