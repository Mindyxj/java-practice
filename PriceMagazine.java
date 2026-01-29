import java.util.Scanner;

public class PriceMagazine
{
	public static void main (String [] args)
	{
		Scanner sc = new Scanner (System.in);

		int quantity;
		double price, total;

		System.out.print("Enter the quantity of magazine : ");
		quantity = sc.nextInt();

		if ( quantity >= 5)
			{ price = 5; }
		else
			{ price = 7; }

		total = quantity * price;
		System.out.printf("\n4The total price of the magazines purchased is RM%.2f%n" , total );
	}
}