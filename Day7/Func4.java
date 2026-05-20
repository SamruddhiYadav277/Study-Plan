/*
124 Function returning array — 
*/

import java.util.Scanner;
public class Func4
{
    public static void main(String[] args)
    {
        int result[] = getArray();

        System.out.println("Array elements are:");

        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i]);
        }
    }

    public static int[] getArray()
    {
        int a[] = {10, 20, 30, 40, 50};

        return a;
    }
}