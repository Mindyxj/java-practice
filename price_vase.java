/*NAME: MINDY TAN XIN JAY
MATRIC NUMBER : MS2517203276
PRACTICUM CLASS : F14
DATE : 8 JANUARY 2026 */

import java.util.Scanner; //import scanner

public class price_vase //class name
{
	public static void main (String [] args) //main method
	{
		Scanner objPrice = new Scanner (System.in); //object scanner

		//declare
		int ceramic, glass;
		double price_ceramic, price_glass, price_all;

		//prompt user
		System.out.print("Enter quantity of Ceramic Vase : ");
		ceramic = objPrice.nextInt(); //user input

		System.out.print("Enter quantity of Glass Vase : ");
		glass = objPrice.nextInt();

		//calculation
		price_ceramic = (ceramic*80) + (ceramic*8);
		price_glass = (glass*60) + (glass*6);
		price_all = price_ceramic + price_glass;

		//output statement
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Total price for Ceramic Vase is : RM" + price_ceramic );
		System.out.println("Total price for Glass Vase is : RM" + price_glass );
		System.out.println("Total price for all vases is : RM" + price_all );
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
	}
}