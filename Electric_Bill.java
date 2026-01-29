import java.util.Scanner;

public class Electric_Bill
{
	public static void main (String [] args)
	{
		Scanner sc = new Scanner (System.in);

		double usage,bill;

		System.out.print("Enter the usage (watt) : ");
		usage = sc.nextInt();

		if (usage <= 1000 )
			{ bill = usage * 0.20; }
		else
			{ bill = (1000 * 0.20) + ((usage - 1000)*0.10); }

		System.out.printf("Your electric bill is RM%.2f%n" , bill);
	}
}