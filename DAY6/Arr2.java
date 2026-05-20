/*
102 Rotate array right LC 189
*/
import java.util.Scanner;
public class Arr2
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
		System.out.println("Array before right rotation is");
		for(int i=0;i<n;i++)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println();
		int temp=a[n-1];
		for(int i=(n-1);i>0;i--)
		{
			a[i]=a[i-1];
			
		}
		a[0]=temp;
		System.out.println("Array after right rotation is");
		for(int i=0;i<n;i++)
		{
			System.out.print(a[i]+" ");
		}
	}
}
		