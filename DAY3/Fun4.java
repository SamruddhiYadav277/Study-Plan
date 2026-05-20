/*
44 Function to calculate factorial
*/
import java.util.Scanner;
public class Fun4
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first number");
		int a=sc.nextInt();
		
		int result=fact(a);
		System.out.println( "factorial is:"+result);
		
	}
	public static int fact(int a)
	{
		int fact=1;
		for(int i=a;i>=1;i--)
		{
			fact=fact*i;
		}
		return fact;
		
	}
}
		