import java.util.Scanner;

public class PositiveNum
{
	public static void main ( String [] args )
	{
		Scanner obj = new Scanner (System.in);

		System.out.print("Enter a number : ");
		int num = obj.nextInt();

		if (num > 0)
		{
			System.out.println("Positive number entered");
		}
	}
}