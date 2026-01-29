import java.util.Scanner;

public class SmallestNumber
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner (System.in);

		int time,num,smallest;

		System.out.print("Enter a times of input : ");
		time = sc.nextInt();

		System.out.print("Enter a number : ");
		num = sc.nextInt();

		smallest = 99999;

		for (int i=2 ; i<=time ; i=i+1 )
		{
			System.out.print("Enter a number : ");
			num = sc.nextInt();

			if ( num < smallest )
				{ smallest = num; }
		}

		System.out.println("The smallest number is " + smallest );
	}
}