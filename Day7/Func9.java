/*
129 Nested function logic
*/

public class Func9
{
	public static void main(String[] args)
    {
        outer();
    }
    public static void outer()
    {
        System.out.println("Outer Function");

        inner();
    }

    public static void inner()
    {
        System.out.println("Inner Function");
    }

    
}