import java.util.Scanner;

public class OpenOrClose
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner (System.in);

		double hour;

		System.out.print("Enter the current hour : ");
		hour = sc.nextDouble();

		if (hour >= 9 && hour <= 21)
			{ System.out.println("The store is open."); }
		else
			{ System.out.println("The store is closed."); }
	}
}