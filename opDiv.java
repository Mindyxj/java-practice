import java.util.Scanner;

public class opDiv
{
	public static void main (String args[])
	{
		Scanner myObj = new Scanner (System.in);

		System.out.print("Enter first integer :");
		int int1 = myObj.nextInt();

		System.out.print("Enter second integer :");
		int int2 = myObj.nextInt();

		int div = int1 / int2;

		System.out.println(int1 + " divide by " +int2 + " = " +div );
	}
}