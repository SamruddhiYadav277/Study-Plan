/*
103 Find missing number LC 268 
*/
import java.util.Scanner;
public class Arr3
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
		
		int sum=0;
        for(int i=0;i<n;i++)
        {
            sum=sum+a[i];
        }
        int expected= n*(n+1)/2;
        int missing = expected-sum;
        
		System.out.println("The missing value in Array is: " + missing);
		
	}
}
		