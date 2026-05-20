/*
43 Function to check prime number 
*/
import java.util.Scanner;
public class Fun3
{
	public static void main (String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first number");
		int n=sc.nextInt();
		isprime(n);
		
		
	}
	
    public static void isprime(int n)
    {
        boolean isprime = true;

        if(n <= 1)
        {
            isprime = false;
        }
        else
        {
            for(int i = 2; i <= n / 2; i++)
            {
                if(n % i == 0)
                {
                    isprime = false;
                    break;
                }
            }
        }

        if(isprime == true)
        {
            System.out.println("Prime number");
        }
        else
        {
            System.out.println("Not a prime number");
        }
    }
}