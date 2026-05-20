/*
121 Function overloading example — 
*/
import java.util.Scanner;
public class Func1
{
	public static void main(String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the First Number");
		int a=sc.nextInt();
		System.out.println("Enter the Second  Number");
		int b=sc.nextInt();
		System.out.println("Enter the Third Number");
		int c=sc.nextInt();
		add(a,b);
		add(a,b,c);
		add(12.3,5.7);
	}
	public static void add(int a,int b)
	{
		int add=a+b;
		System.out.println("Addition of two numbers is:"+ add);
	}
	public static void add(int a,int b,int c)
	{
		int add=a+b+c;
		System.out.println("Addition of three numbers is:"+ add);
	}
	public static void add(double a,double b)
	{
		double add=a+b;
		System.out.println("Addition of two double numbers is:"+ add);
	}
}