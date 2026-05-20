/*
13. Print Duplicate Characters (No LeetCode)
Given a string, identify and print all characters that occur more than once in the string. Each
duplicate character should be printed only once.
Example: Input: "programming" → Output: "r g m"
*/
import java.util.Scanner;
public class DupStr
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		System.out.println("Duplicate characters are:");

        for(int i = 0; i < str.length(); i++) {

            int count = 0;

            
            for(int j = 0; j < str.length(); j++) 
			{

                if(str.charAt(i) == str.charAt(j)) 
				{
                    count++;
                }
            }

            
            boolean alreadyPrinted = false;

            for(int k = 0; k < i; k++) 
			{

                if(str.charAt(i) == str.charAt(k)) 
				{
                    alreadyPrinted = true;
                    break;
                }
            }

            if(count > 1 && !alreadyPrinted) 
			{
                System.out.print(str.charAt(i) + " ");
            }
        }
    }
}
			