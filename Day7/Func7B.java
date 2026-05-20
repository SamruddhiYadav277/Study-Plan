/*
7.Call by Reference using array
*/

import java.util.Scanner;

public class Func7B
{
    public static void change(int a[])
    {
        a[0] = a[0] + 10;

        System.out.println("Inside Function = " + a[0]);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[1];

        System.out.print("Enter number: ");
        arr[0] = sc.nextInt();

        System.out.println("Before Function = " + arr[0]);

        change(arr);

        System.out.println("After Function = " + arr[0]);
    }
}