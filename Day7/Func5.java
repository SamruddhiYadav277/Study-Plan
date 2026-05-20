/*
127 Call by value and reference
*/

public class Func5
{
	public static void main(String[] args)
    {
        int a = 5;

        System.out.println("Before function: " + a);

        value(a);

        System.out.println("After function: " + a);
    }
    public static void value(int x)
    {
        x = x + 10;
        System.out.println("Inside function: " + x);
    }

    
}