import java.util.Scanner; //import scanner

public class OvertimePay //class name
{
	public static void main (String [] args) //main method
	{
		Scanner ObjPay = new Scanner (System.in); //object scanner

		//declare variable
		double hour, overtime;

		//Prompt user
		System.out.print("Please enter your working hour : ");
		hour = ObjPay.nextDouble();

		//calculation
		overtime = hour * 5;

		//display output
		System.out.print("\nYour overtime pay is RM" + String.format("%.2f",overtime) + "\n" );
	}
}