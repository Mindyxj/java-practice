import java.util.Scanner;

public class cost_powerbank
{
	public static void main (String [] args)
	{
		Scanner costpb = new Scanner (System.in);

		int quant_high, quant_standard;
		double price_high, price_standard, total;

		System.out.print("Enter quantity of High Capacity : ");
		quant_high = costpb.nextInt();

		System.out.print("Enter quantity of Standard Capacity : ");
		quant_standard = costpb.nextInt();

		price_high = (quant_high*150) - (quant_high*20);
		price_standard = (quant_standard*100) - (quant_standard*10);
		total = price_high + price_standard;

		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Total price for High Capacity is : RM" + price_high);
		System.out.println("Total price for Standard Capacity is : RM" + price_standard);
		System.out.println("Total price for both power bank is : RM" + total);
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
	}
}