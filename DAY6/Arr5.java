/*
105 Pair with given sum LC 1
*/
import java.util.Scanner;
public class Arr5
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
		System.out.println("Enter the target sum");
		int target=sc.nextInt();
		
		for(int i=0;i<n;i++)
		{
			for(int j=i;j<n;j++)
			{
				if(a[j] + a[j-i] == target)
				{
					System.out.println(a[j] + " " + a[j-i]);
				}
			}
			
		}
		
	}
}
		