/*
57 Recursive binary search
*/
import java.util.Scanner;

public class Fun17
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array size");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements in sorted order");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter target element to find");
        int t = sc.nextInt();

        int result = binary(a, 0, n - 1, t);

        if(result != -1)
        {
            System.out.println("Value found at index " + result);
        }
        else
        {
            System.out.println("Value not found");
        }
    }

    public static int binary(int a[], int L, int R, int t)
    {
        if(L > R)
        {
            return -1;
        }

        int mid = L + (R - L) / 2;

        if(a[mid] == t)
        {
            return mid;
        }

        if(a[mid] < t)
        {
            return binary(a, mid + 1, R, t);
        }
        else
        {
            return binary(a, L, mid - 1, t);
        }
    }
}