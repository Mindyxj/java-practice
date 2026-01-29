import java.util.Scanner; //import scanner

public class cost_usb //class name
{
	public static void main (String [] args) //main method
	{
		Scanner usb = new Scanner (System.in); //object scanner

		//declare variable
		int quan_32, quan_64;
		double price_32, price_64, total;

		//Prompt user
		System.out.print("Enter quantity of USB drive (32GB) : ");
		quan_32 = usb.nextInt(); //user input

		System.out.print("Enter quantity of USB drive (64GB) : ");
		quan_64 = usb.nextInt();

		//calculation
		price_32 = (quan_32*25) + (quan_32*2.5);
		price_64 = (quan_64*40) + (quan_64*4);
		total = price_32 + price_64;

		//Display output - Output Statement
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Total price of USB drive (32GB) is : RM" + price_32);
		System.out.println("Total price of USB drive (64GB) is : RM" + price_64);
		System.out.println("Total price for both type of USB drive is : RM" + total);
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
	}
}