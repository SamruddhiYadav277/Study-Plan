/*
17. Remove Vowels from a String

Given a string, remove all vowels
(a, e, i, o, u) from it.

Example:
Input:  "education"
Output: "dctn"
*/

import java.util.Scanner;

public class RemoveVowels 
{

    public static void main(String[] args) 
	{

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String str = sc.nextLine();

        String result = "";

        for(int i = 0; i < str.length(); i++) 
		{

            char ch = Character.toLowerCase(str.charAt(i));

            
            if(ch != 'a' && ch != 'e' && ch != 'i' &&
               ch != 'o' && ch != 'u') 
			   {

                 result = result + str.charAt(i);
               }
        }

        System.out.println("String after removing vowels:");
        System.out.println(result);
    }
}