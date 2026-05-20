/*
10. Concatenate Two Strings (No LeetCode)
Given two strings, combine them into a single string and return the result. The original order of
characters must remain unchanged.
Example: Input: "Hello", "World" → Output: "HelloWorld"
*/
import java.util.Scanner;

public class AddString 
{
    public static void main(String[] args) 
	{

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string 1:");
        String str1 = sc.nextLine();
		System.out.println("Enter the string 2:");
        String str2 = sc.nextLine();

        String result= str1 + str2;

       

        System.out.println("String is:");
        System.out.println(result);
    }
}