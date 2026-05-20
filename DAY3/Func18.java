/*
59 Recursive decimal to binary 
*/
import java.util,Scanner;
public class Func18
{
	public static void main(String [] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the decimal number");
		int n=sc.nextInt();
		System.out.println("Binary is:);
		binary(n);
	}
	public static int binary(int n)
	{
		 if(n == 0)
        {
            return;
        }

        decimalToBinary(n / 2);

        System.out.print(n % 2);
	}
}