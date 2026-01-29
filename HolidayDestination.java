import java.util.Scanner;

public class HolidayDestination
{
	public static void main (String [] args)
	{
		Scanner sc = new Scanner (System.in);

		int num;

		System.out.print("Enter a number : ");
		num = sc.nextInt();

		if ( num == 1 )
			{ System.out.println("Pulau Langkawi"); }
		else if ( num == 2 )
			{ System.out.println("Cameron Highland"); }
		else if ( num == 3 )
			{ System.out.println("Genting Highland"); }
		else if ( num == 4 )
			{ System.out.println("Bukit Merah"); }
		else
			{ System.out.println("Your choice is not in the list"); }
	}
}