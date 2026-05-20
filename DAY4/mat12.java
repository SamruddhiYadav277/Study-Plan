/*
72 Check symmetric matrix LC 867 
*/
import java.util.*;

public class mat12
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

        boolean issymmetric = true;
		
		if(r!=c)
		{
			issymmetric=false;
		}

        for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    
                    if(mat[i][j]!= mat[j][i])
                    {
                        issymmetric = false;
                    }
                    
                    
 
                }
            }
        

        if(issymmetric)
        {
            System.out.println("Symetric Matrix");
        }
        else
        {
            System.out.println("Not symmetric Matrix");
        }
    }
}