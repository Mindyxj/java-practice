import java.util.Scanner;

public class CarRental
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner (System.in);

		double hour, charge;

		System.out.print("Enter the hour rented : ");
		hour = sc.nextDouble();

		if (hour<=24)
			{ charge = 60; }
		else
			{ charge =60 + ((hour-24)*5); }

		System.out.printf("The charge of the car rental is RM%.2f%n" , charge );
	}
}