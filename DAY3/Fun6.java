/*
46 Function to find GCD
*/
import java.util.Scanner;
public class Fun6
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first number");
		int a=sc.nextInt();
		System.out.println("Enter the Second  number");
		int b=sc.nextInt();
		
		int result=gcd(a,b);
		System.out.println("GCD is : "+ result);
		
	}
	public static int gcd(int a,int b)
	{ 
	   int gcd=1;
	   
	   for(int i=1;i<=a && i<=b;i++)
	   {
		   if(a%i==0 && b%i==0)
		   {
			   gcd=i;
		   }
		
	   }
	    return gcd;
    }
}
		