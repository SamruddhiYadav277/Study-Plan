/*
56 Recursive palindrome check
*/

import java.util.Scanner;

public class Fun16
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String str = sc.nextLine();

        char[] s = str.toCharArray();

        boolean result = isPalindrome(s, 0, s.length - 1);

        if(result)
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not Palindrome");
        }
    }

    public static boolean isPalindrome(char[] s, int start, int end)
    {
        if(start >= end)
        {
            return true;
        }

        if(s[start] != s[end])
        {
            return false;
        }

        return isPalindrome(s, start + 1, end - 1);
    }
}