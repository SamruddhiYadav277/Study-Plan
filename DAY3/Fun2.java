/*
42 Function to swap two numbers
*/
import java.util.Scanner;
public class Fun2
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first number");
		int a=sc.nextInt();
		System.out.println("Enter the Second  number");
		int b=sc.nextInt();
		swap(a,b);
		
		
	}
	public static void swap(int a,int b)
	{ 
	    a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After Swapping");
		System.out.println("a="+a);
		System.out.println("b="+b);
		
	}
}
		