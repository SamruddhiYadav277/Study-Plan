/*
87 Longest common prefix LC 14 
*/
import java.util.Scanner;

public class Str7
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of strings");
        int n = sc.nextInt();

        String[] a = new String[n];

        System.out.println("Enter strings");

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.next();
        }

        String prefix = a[0];
		for(int i = 1; i < n; i++)
        {
            while(a[i].indexOf(prefix) != 0)
            {
                prefix = prefix.substring(0, prefix.length() - 1);

                if(prefix.equals(""))
                {
                    break;
                }
            }
        }

        System.out.println("Common Prefix = " + prefix);
    }
}