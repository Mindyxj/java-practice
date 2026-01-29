import java.util.Scanner;

public class price_Tshirt
{
	public static void main (String [] args)
	{
		Scanner tshirt = new Scanner (System.in);
		
		int quan_cotton, quan_poly;
		double price_cotton, price_poly, total;
		
		System.out.print("Enter quantity of cotton t-shirt : ");
		quan_cotton = tshirt.nextInt();
		
		System.out.print("Enter quantity of polyester t-shirt : ");
		quan_poly = tshirt.nextInt();
		
		price_cotton = (quan_cotton*40) - (quan_cotton*5);
		price_poly = (quan_poly*30) - (quan_poly*3.50);
		total = price_cotton + price_poly;
		
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Total price for cotton T-shirt is : RM" + price_cotton);
		System.out.println("Total price for polyester T-shirt is : RM" + price_poly);
		System.out.println("Total price for all T-shirt is : RM" + total);
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
	}
}