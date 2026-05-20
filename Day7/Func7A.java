/*
7.Call by Value
*/

import java.util.Scanner;

public class Func7A
{
    

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int a = sc.nextInt();

        System.out.println("Before Function = " + a);

        change(a);

        System.out.println("After Function = " + a);
    }
	
	public static void change(int x)
    {
        x = x + 10;

        System.out.println("Inside Function = " + x);
    }
}