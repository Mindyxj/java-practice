import java.util.Scanner;

public class DiscountCalculator
{
	public static void main(String [] args)
	{
		Scanner scanner = new Scanner (System.in);

		System.out.print("Enter the price of a single item: ");
		double pricePerItem = scanner.nextDouble();

		System.out.print("Enter the number of items: ");
		int quantity = scanner.nextInt();

		double totalPrice = pricePerItem * quantity;

		if (quantity >= 10)
		{
			totalPrice = totalPrice * 0.9;
			System.out.println("\nYou qualify for a 10% discount!");
		}
		else
		{
			System.out.println("\nNo discount applied.");
		}

		//statement for 2 decimal place
		System.out.printf("\nTotal price : RM%.2f%n", totalPrice);

		System.out.println("\nThank you for shopping with us!");
	}
}