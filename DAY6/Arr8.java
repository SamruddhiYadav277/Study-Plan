/*
108 Binary search LC 704 
*/
import java.util.Scanner;
public class Arr8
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
		int index=-1;
		int L=0;
		int R=n-1;
		System.out.println("Enter the Search Key");
		int Skey=sc.nextInt();
		
		while(L<=R)
		{
			int mid=L+(R-L)/2;
			if(a[mid]==Skey)
			{
				index=mid;
				break;
			}
			if(a[mid]<Skey)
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
			System.out.println("value Found");
		}
		else
		{
			System.out.println("Not Found");
		}
			
		 
			
	}
}
		