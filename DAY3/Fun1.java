/*
41 Function to add two numbers
*/
import java.util.Scanner;
public class Fun1
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Ënter the first number");
		int a=sc.nextInt();
		System.out.println("Ënter the Second  number");
		int b=sc.nextInt();
		int result=add(a,b);
		System.out.println( "äddition is:"+result);
		
	}
	public static int add(int a,int b)
	{
		int result=a+b;
		return result;
	}
}
		