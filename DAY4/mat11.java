/*
71 Check identity matrix
*/
import java.util.*;

public class mat11
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the row and column number:");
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

        boolean isidentity = true;

        
        if(r != c)
        {
            isidentity = false;
        }
        else
        {
            for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    
                    if(i == j && mat[i][j] != 1)
                    {
                        isidentity = false;
                    }

                    
                    if(i != j && mat[i][j] != 0)
                    {
                        isidentity = false;
                    }
                }
            }
        }

        if(isidentity)
        {
            System.out.println("Identity Matrix");
        }
        else
        {
            System.out.println("Not Identity Matrix");
        }
    }
}