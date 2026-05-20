/*
97 Reverse words in-place LC 151 
*/

import java.util.Scanner;

public class Str17
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");
        String s = sc.nextLine();

        s = s.trim();

        String[] words = s.split("\\s+");

        String result = "";

        for(int i = words.length - 1; i >= 0; i--)
        {
            result = result + words[i];

            if(i != 0)
            {
                result = result + " ";
            }
        }

        System.out.println("Reversed String:");
        System.out.println(result);
    }
}