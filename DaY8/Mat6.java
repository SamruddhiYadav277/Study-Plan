/*
146 Find saddle point
A saddle point is an element which is:
smallest in its row
largest in its column
*/

import java.util.Scanner;

public class Mat6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter matrix elements:");
        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        int found = 0;

        for(int i = 0; i < r; i++)
        {
            int min = a[i][0];
            int col = 0;

           
            for(int j = 1; j < c; j++)
            {
                if(a[i][j] < min)
                {
                    min = a[i][j];
                    col = j;
                }
            }

            int k;
            for(k = 0; k < r; k++)
            {
                if(a[k][col] > min)
                {
                    break;
                }
            }

            if(k == r)
            {
                System.out.println("Saddle Point = " + min);
                found = 1;
            }
        }

        if(found == 0)
        {
            System.out.println("No Saddle Point");
        }
    }
}
