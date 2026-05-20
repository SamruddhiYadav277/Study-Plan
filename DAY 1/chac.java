/*
6. Find Length Without Built-in Function (No LeetCode)
Given a string, determine its length without using any built-in length function. Traverse the
string manually and count the characters.
Example: Input: "coding" → Output: 6
*/
import java.util.Scanner;
public class chac
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter the String ");
		String str= sc.nextLine();
		int count=0;
			
        for(int i = 0; i < str.length(); i++)
        {
            count++;
        }

        System.out.println("Length = " + count);

        
    }
}