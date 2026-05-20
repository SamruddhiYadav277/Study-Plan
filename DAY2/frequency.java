/*
 Count frequency of array elements 
 
*/

import java.util.Scanner;

public class frequency
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        int[] freq = new int[n];
        boolean[] visited = new boolean[n];

       
        for(int i = 0; i < n; i++)
        {
            if(visited[i])
            {
                continue;
            }

            int count = 1;

            for(int j = i + 1; j < n; j++)
            {
                if(arr[i] == arr[j])
                {
                    count++;
                    visited[j] = true;
                }
            }

            freq[i] = count;
        }

        boolean unique = true;

       
        for(int i = 0; i < n; i++)
        {
            if(freq[i] == 0)
            {
                continue;
            }

            for(int j = i + 1; j < n; j++)
            {
                if(freq[i] == freq[j])
                {
                    unique = false;
                    break;
                }
            }
        }

        if(unique)
        {
            System.out.println("True");
        }
        else
        {
            System.out.println("False");
        }
    }
}