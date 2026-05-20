/*
104 Find duplicate number LC 287 
*/
import java.util.Scanner;
public class Arr4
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
		
		int duplicate=-1;
		for(int i=0;i<n;i++)
		{
			for(int j=i+1;j<n;j++)
			{
				if(a[i]==a[j])
				{
					duplicate=a[i];
				}
			}
		}
		System.out.println("Duplicate element in array is"+ duplicate);
		
	}
}
		