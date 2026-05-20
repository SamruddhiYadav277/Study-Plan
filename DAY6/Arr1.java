/*
101 Rotate array left LC 189 

*/
import java.util.Scanner;
public class Arr1
{
	public static void main (String []args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		
		int a[]=new int[n];
		System.out.println("Enter the elements of an array");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Array before left rotation is");
		for(int i=0;i<n;i++)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println();
		int temp=a[0];
		for(int i=0;i<n-1;i++)
		{
			a[i]=a[i+1];
			
		}
		a[n-1]=temp;
		System.out.println("Array after left rotation is");
		for(int i=0;i<n;i++)
		{
			System.out.print(a[i]+" ");
		}
	}
}
		