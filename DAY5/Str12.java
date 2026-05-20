/*
import java.util.*;
*/
import java.util.Scanner;
public class Str12
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String");
        String word = sc.nextLine();

        int count = 0;

        for(char ch = 'a'; ch <= 'z'; ch++)
        {
            boolean small = false;
            boolean capital = false;

            for(int i = 0; i < word.length(); i++)
            {
                if(word.charAt(i) == ch)
                {
                    small = true;
                }

                if(word.charAt(i) == (char)(ch - 32))
                {
                    capital = true;
                }
            }

            if(small == true && capital == true)
            {
                count++;
            }
        }

        System.out.println(count);
    }
}
