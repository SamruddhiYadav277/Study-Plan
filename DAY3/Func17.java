/*
57 Recursive binary search
*/
import java.util.Scanner;
public class Fun17
{
	public static void main(String args);
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Array size");
		int a[]=new int[n];
		System.out.println("Enter elemnts in sorted  ");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter target element to find");
		int t=sc.nextInt();
		binary(int a[],int t);
		
	}
	public static int binary(int a[],int t)
	{
		int index=-1;
		int L=0,R=n-1;
		
		while(L<=R)
		{
		  int mid=L+(R-L)/2;
		  if(a[mid]==skey)
		  {
			 index=mid;
		     break;
		  }
		  if(a[mid]<skey)
		  {
			L=  mid+1;
		  } 
		  else
		  {
		    R= mid-1;
		  }
	 }
	 if(index!=-1)
	 {
		 System.out.println("Value found");
	 }
	 else
	 {
	   System.out.println("Value not found");
	 }
   }
}
		
