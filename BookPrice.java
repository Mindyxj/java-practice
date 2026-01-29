import java.util.Scanner;

public class BookPrice
{
	public static void main ( String [] args )
	{
		Scanner obj = new Scanner (System.in);

		int numBook, discount;
		double bookPrice, totalPrice;

		System.out.print("Number of books : ");
		numBook = obj.nextInt();

		System.out.print("Enter book price : ");
		bookPrice = obj.nextDouble();

		if (numBook < 20)
			{ discount = 5;
			totalPrice = (numBook * bookPrice) * 0.95; }
		else if (numBook < 40 )
			{ discount = 10;
			totalPrice = (numBook * bookPrice) * 0.90; }
		else
			{ discount = 15;
			totalPrice = (numBook * bookPrice) * 0.85; }

		System.out.println("=====================================================");
		System.out.println("Eligible for " + discount + "% discount");
		System.out.printf("The Total price = RM%.2f%n" , totalPrice);
	}
}