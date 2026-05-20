/*
142 Search Element in Sorted Matrix - LC 74
*/
import java.util.Scanner;

public class Mat2
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of rows");
		int r = sc.nextInt();

		System.out.println("Enter number of columns");
		int c = sc.nextInt();

		int a[][] = new int[r][c];

		System.out.println("Enter matrix elements");
		for(int i = 0; i < r; i++)
		{
			for(int j = 0; j < c; j++)
			{
				a[i][j] = sc.nextInt();
			}
		}

		System.out.println("Enter element to search");
		int target = sc.nextInt();

		int low = 0;
		int high = (r * c) - 1;

		boolean found = false;

		while(low <= high)
		{
			int mid = (low + high) / 2;

			int row = mid / c;
			int col = mid % c;

			if(a[row][col] == target)
			{
				found = true;
				break;
			}
			else if(a[row][col] < target)
			{
				low = mid + 1;
			}
			else
			{
				high = mid - 1;
			}
		}

		if(found)
		{
			System.out.println("Element Found");
		}
		else
		{
			System.out.println("Element Not Found");
		}
	}
}