/*
58 Recursive GCD
*/

import java.util.Scanner;

public class Fun18
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements");

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int min = a[0];
        int max = a[0];

        for(int i = 0; i < n; i++)
        {
            if(a[i] < min)
            {
                min = a[i];
            }

            if(a[i] > max)
            {
                max = a[i];
            }
        }

        int result = gcd(min, max);

        System.out.println("GCD is: " + result);
    }

    public static int gcd(int a, int b)
    {
        if(b == 0)
        {
            return a;
        }

        return gcd(b, a % b);
    }
}