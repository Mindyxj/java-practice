import java.util.Scanner;

public class ParkingFee
{
	public static void main(String [] args)
	{
		Scanner obj = new Scanner (System.in);

		double hour, parkingFee;

		System.out.print("Enter parking hour : ");
		hour = obj.nextInt();

		if (hour <= 1)
		{
			parkingFee = 3.5;
		}
		else
		{
			parkingFee = 3.5 + (hour-1);
		}

		System.out.printf("Parking fee is RM%.2f%n", parkingFee );
	}
}