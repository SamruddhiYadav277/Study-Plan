/*
130 Menu-driven calculator using 
functions — 
*/
import java.util.Scanner;
public class Func10
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		
		int ch;

		do
		{
			System.out.println("\nMenu");
			System.out.println("1. Addition");
			System.out.println("2. Substraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Mod");
			System.out.println("6. Exit");

			System.out.println("Enter your Choice");
			ch = sc.nextInt();
			
		 if(ch>=1 && ch<=5)
		 {
			
		   System.out.println("Enter the first Number");
		   int a=sc.nextInt();
		   System.out.println("Enter the Second Number");
		   int b=sc.nextInt();
		
		   switch(ch)
		   {
			 case 1:
			 System.out.println("Addition of two numers is:"+ add(a,b));
			 break;
			 
			 case 2:
			 System.out.println("Substraction of two numers is:"+ sub(a,b));
			 break;
			 
			 case 3:
			 System.out.println("Muiltiplication of two numers is:"+ mul(a,b));
			 break;
			 
			 case 4:
			 if(b!=0)
			 {
			   System.out.println("Division of two numers is:"+ div(a,b));
			 }
			 else
			 {
				 System.out.println("Cannot Divide by Zero");
			 }
			 break;
			 
			 case 5:
			 System.out.println("Modulus of two numers is:"+ mod(a,b));
			 break;
		   }
		 }
		 else if(ch == 6)
            {
                System.out.println("Exiting...");
            }
            else
            {
                System.out.println("Invalid Choice");
            }

        } while(ch != 6);
		
	}
	public static int add(int a,int b)
	{
		return a+b;
	}
    public static int sub(int a,int b)
	{
		return a-b;
	}
    public static int mul(int a,int b)
	{
		return a*b;
	}
    public static int div(int a,int b)
	{
		return a/b;
	}
    public static int mod(int a,int b)
	{
		return a%b;
	}
}
	