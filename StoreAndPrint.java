/*Input 10 integer ,store and print on screen*/

import java.util.Scanner;

public class StoreAndPrint
{
	public static void main (String [] args)
	{
		Scanner input = new Scanner (System.in);

		int [] num = new int [10];

		for (int i=0 ; i<num.length ; i=i+1 )
		{
			System.out.print("Enter array number at index [" + i + "] : ");
			num [i] = input.nextInt();
		}

		System.out.print("\n");

		for (int i=0 ; i<num.length ; i=i+1 )
		{
			System.out.println("The number at index [" + i + "] is : " + num [i]);
		}

		int total = 0;
		for ( int i=0 ; i<num.length ; i=i+1 )
		{
			total = total + num [i];
		}

		double average = total / num.length ;

		System.out.println("\nThe total of the array is " + total );
		System.out.println("The average of the array is " + average );
	}
}