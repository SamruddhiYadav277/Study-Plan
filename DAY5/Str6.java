/*

*/
import java.util.Scanner;

public class Str6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter elements");

        for(int i = 0; i < n; i++)
        {
            nums[i] = sc.nextInt();
        }

        boolean[] visited = new boolean[n];

        int[] ans = new int[n];

        permute(nums, visited, ans, 0);
    }

    public static void permute(int[] nums, boolean[] visited, int[] ans, int index)
    {
        // permutation completed
        if(index == nums.length)
        {
            for(int i = 0; i < ans.length; i++)
            {
                System.out.print(ans[i] + " ");
            }

            System.out.println();
            return;
        }

        for(int i = 0; i < nums.length; i++)
        {
            if(visited[i] == false)
            {
                ans[index] = nums[i];

                visited[i] = true;

                permute(nums, visited, ans, index + 1);

                visited[i] = false;
            }
        }
    }
}