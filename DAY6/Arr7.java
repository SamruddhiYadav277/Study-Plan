/*
107 Maximum subarray sum LC 53
*/
import java.util.Scanner;
public class Arr7
{
	public static void main(String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the array size");
		int n= sc.nextInt();
		
		int a[]=new int[n];
		System.out.println("Enter the elements of an array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int currentSum = a[0];
        int maxSum = a[0];
        
        for (int i = 1; i < n; i++) {
            
         
            if (currentSum < 0) 
            {
                currentSum = a[i];
            } 
            else
            {
                currentSum = currentSum + a[i];
            }
            
            
            if (currentSum > maxSum)
            {
                maxSum = currentSum;
            }
        }
        
        System.out.println("maxSum is : " + maxSum);
	}
}
		