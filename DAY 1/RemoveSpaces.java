/*
Remove all spaces from a string without changing
the order of remaining characters.

Example:
Input:  "a b c d"
Output: "abcd"
*/

import java.util.Scanner;

public class RemoveSpaces 
{
    public static void main(String[] args) 
	{

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String str = sc.nextLine();

        String result = "";

        for(int i = 0; i < str.length(); i++) 
		{

            // Add character only if it is not a space
            if(str.charAt(i) != ' ') 
			{
                result = result + str.charAt(i);
            }
        }

        System.out.println("String after removing spaces:");
        System.out.println(result);
    }
}