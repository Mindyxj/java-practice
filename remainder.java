import java.util.Scanner;

public class remainder
{
	public static void main (String args [])
	{
		Scanner rem = new Scanner (System.in);

		System.out.print("First number : ");
		int num1 = rem.nextInt();

		System.out.print("Second number : ");
		int num2 = rem.nextInt();

		int remain = num1 % num2;

		System.out.println("\nThe remainder of the division for the two numbers is " + remain);
	}
}