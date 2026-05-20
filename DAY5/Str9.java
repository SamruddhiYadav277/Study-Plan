/*
89 Integer to string conversion LC 12 
*/
import java.util.Scanner;

public class Str9
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter number");
		int n=sc.nextInt();
		
		String s=String.valueOf(n);
		
		System.out.println("String is "+s);
	}
}