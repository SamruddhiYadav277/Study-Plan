/*
45 Function to calculate Power
*/
import java.util.Scanner;
public class Fun5
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first number");
		int a=sc.nextInt();
		System.out.println("Enter the power of number");
		int p=sc.nextInt();
		
		int result=pow(a,p);
		System.out.println( "power is:"+result);
		
	}
	public static int pow(int a,int p)
	{
	    int power=1;	
		for(int i=1;i<=p;i++)
		{
		   power=a*power;
		}
		return power;
		  
		
	}
}
		
