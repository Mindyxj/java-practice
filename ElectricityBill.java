import java.util.Scanner;

public class ElectricityBill
{
	public static void main (String [] args)
	{
		Scanner obj = new Scanner (System.in);

		int usage;
		double bill;

		System.out.print("Enter electricity usage : ");
		usage = obj.nextInt();

		if (usage <= 100)
			{ bill = usage * 0.23; }
		else if (usage <=200)
			{ bill = (100*0.23) + ((usage-100)*0.25); }
		else if (usage <= 400)
			{ bill = (100*0.23) + (100*0.25) + ((usage-200)*0.30); }
		else
			{ bill = (100*0.23) + (100*0.25) + (200*0.30) + ((usage-400)*0.4); }

		System.out.println("******************************************************");
		System.out.println("\nYour electricity usage is " + usage);
		System.out.printf("Your electricity bill is RM%.2f%n" , bill );
	}
}