/*
74 Check Lower triangular matrix —
*/
import java.util.*;

public class mat14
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

        boolean islowertri = true;
		
		if(r!=c)
		{
			islowertri=false;
		}

        for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    
                    if(i < j && mat[i][j] != 0)
                    {
                      islowertri = false;
					  break;
                    }
                    
                    
 
                }
            }
        

        if(islowertri)
        {
            System.out.println("lower triangular matrix");
        }
        else
        {
            System.out.println("Not lower triangular matrix");
        }
    }
}