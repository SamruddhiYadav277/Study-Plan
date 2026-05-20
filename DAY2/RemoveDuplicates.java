/*
33 Remove duplicate elements 
*/

import java.util.Scanner;

public class RemoveDuplicates 
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) 
		{
            arr[i] = sc.nextInt();
        }

        int[] temp = new int[n];
        int k = 0; 

        for (int i = 0; i < n; i++) 
		{
            boolean isDuplicate = false;

            for (int j = 0; j < k; j++) 
			{
                if (arr[i] == temp[j]) 
				{
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                temp[k] = arr[i];
                k++;
            }
        }

        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < k; i++) 
		{
            System.out.print(temp[i] + " ");
        }

        
    }
}