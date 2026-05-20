/*
5 Print spiral matrix LC 54 
*/
import java.util.*;

public class mat15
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

        int top = 0;
        int bottom = r - 1;
        int left = 0;
        int right = c - 1;

        System.out.println("Spiral elements:");

        while(top <= bottom && left <= right)
        {
            // top row
            for(int j = left; j <= right; j++)
            {
                System.out.print(mat[top][j] + " ");
            }
            top++;

            // right column
            for(int i = top; i <= bottom; i++)
            {
                System.out.print(mat[i][right] + " ");
            }
            right--;

            // bottom row
            for(int j = right; j >= left; j--)
            {
                System.out.print(mat[bottom][j] + " ");
            }
            bottom--;

            // left column
            for(int i = bottom; i >= top; i--)
            {
                System.out.print(mat[i][left] + " ");
            }
            left++;
        }
    }
}