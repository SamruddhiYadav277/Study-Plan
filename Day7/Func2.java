/*
122 Recursive function for factorial LC 509
*/
import java.util.Scanner;
public class Func2
{
	public static void main(String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number");
		int a=sc.nextInt();
		
		int result=fact(a);
		System.out.println("Factorial of numbers is:"+ result);
	}
	public static int fact(int n)
	{
		
		if(n==0 || n==1)
		{
			return 1;
		}
		
		return n*fact(n-1);
	}
}
	