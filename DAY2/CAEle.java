/*
30 Copy array elements 
*/
import java.util.Scanner;

public class CAEle
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
		
		int b[]=new int[n];
        for (int i = 0; i < n; i++) 
		{
            b[i] = a[i];
        }

        
        System.out.println("Copied array elements:");
        for (int i = 0; i < n; i++) 
		{
            System.out.print(b[i] + " ");
        }

        
    }
}
    
