/*
Recursive Reverse String using User Input
*/

import java.util.Scanner;

public class Fun15
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String str = sc.nextLine();

        char[] s = str.toCharArray();

        reverse(s, 0, s.length - 1);

        System.out.println("Reversed String:");

        for(int i = 0; i < s.length; i++)
        {
            System.out.print(s[i]);
        }
    }

    public static void reverse(char[] s, int start, int end)
    {
        if(start >= end)
        {
            return;
        }

        char temp = s[start];
        s[start] = s[end];
        s[end] = temp;

        reverse(s, start + 1, end - 1);
    }
}