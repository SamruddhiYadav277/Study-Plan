/*
112 Find leaders in array —
*/
import java.util.Scanner;
public class Arr12
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Array Size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the Elemnts of an array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		int max=a[n-1];
		System.out.println("The leader elemnts are");
		System.out.print(max+" ");
		
		for(int i=(n-2);i>=0;i--)
		{
			if(a[i]>max)
			{
			  max=a[i];
			  System.out.print(max+" ");
			}
		}
	}
}
			
			
		 