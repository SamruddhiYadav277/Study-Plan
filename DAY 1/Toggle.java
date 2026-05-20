/*
18. Toggle Case of Characters

Given a string, convert uppercase letters
to lowercase and lowercase letters to uppercase.

Example:
Input:  "HeLLo"
Output: "hEllO"
*/

import java.util.Scanner;

public class Toggle
{

    public static void main(String[] args) 
	{

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String str = sc.nextLine();

        String result = "";

        for(int i = 0; i < str.length(); i++) 
		{

            char ch = str.charAt(i);

          
            if(ch >= 'A' && ch <= 'Z') 
			{

                result = result + (char)(ch + 32);
            }

            
            else if(ch >= 'a' && ch <= 'z') 
			{

                result = result + (char)(ch - 32);
            }

            
            else 
			{

                result = result + ch;
            }
        }

        System.out.println("String after toggle case:");
        System.out.println(result);
    }
}