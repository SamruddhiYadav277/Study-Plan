/*
73 Check upper triangular matrix —
*/
import java.util.*;

public class mat13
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

        boolean isuppertri = true;
		
		if(r!=c)
		{
			isuppertri=false;
		}

        for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    
                    if(i > j && mat[i][j] != 0)
                    {
                      isuppertri = false;
					  break;
                    }
                    
                    
 
                }
            }
        

        if(isuppertri)
        {
            System.out.println("upper triangular matrix");
        }
        else
        {
            System.out.println("Not upper triangular matrix");
        }
    }
}