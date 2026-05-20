/*
20. Find ASCII Value of Characters

Given a character or string, print the ASCII
value corresponding to each character.

Example:
Input:  "A"
Output: 65
*/

import java.util.Scanner;

public class ASCIIValue1
{

    public static void main(String[] args) 
	{

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("ASCII values are:");

        for(int i = 0; i < str.length(); i++) 
		{

            char ch = str.charAt(i);

            
            int ascii = (int) ch;

            System.out.println(ch + " = " + ascii);
        }
    }
}