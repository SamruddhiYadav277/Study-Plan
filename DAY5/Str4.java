/*
84 Check rotation of strings LC 796 
*/
import java.util.*;
public class Str4
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String s=sc.nextLine();
		
		System.out.println("Enter the goal ");
		String goal=sc.nextLine();
		
		boolean rotateString=true;
		if(s.length()!=goal.length())
		{
			rotateString=false;
		}
		
		String  temp=s+s;
		if(temp.contains(goal))
		{
			rotateString=true;
		}
		else
		{
			rotateString=false;
		}
		
		if(rotateString)
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
	}
}
			