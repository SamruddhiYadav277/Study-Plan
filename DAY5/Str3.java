/*
83 Smallest word in sentence LC 720 
*/
import java.util.*;
public class Str3
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string ");
		String s=sc.nextLine();
		
		String [] w=s.split(" ");
		String sm=w[0];
		
		for(int i=0;i<w.length;i++)
		{
			if(w[i].length() < sm.length())
            {
                sm = w[i];
            }
		}
		System.out.println("Smallest word is:" + sm);
	}
}