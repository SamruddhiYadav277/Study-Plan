/*
82 Longest word in sentence LC 720 
*/
import java.util.*;
public class Str2
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string ");
		String s=sc.nextLine();
		
		String [] w=s.split(" ");
		String la=w[0];
		
		for(int i=0;i<w.length;i++)
		{
			if(w[i].length() > la.length())
            {
               la = w[i];
            }
		}
		System.out.println("longest word is:" + la);
	}
}