import java.util.Scanner;

public class ElectricBill
{
	public static void main(String [] args)
	{
		Scanner obj = new Scanner (System.in);

		double payment, unit;

		System.out.print("Enter unit used : ");
		unit = obj.nextDouble();

		if (unit <= 100)
			{ payment = unit * 0.20; }
		else
			{ payment = (100 * 0.20) + ((unit-100) * 0.23); }

		System.out.println("Electricity payment : RM" + payment );
	}
}