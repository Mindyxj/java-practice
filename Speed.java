/* NAME : MINDY TAN XIN JAY
MATRIC NO : MS2517203276
CLASS : F14
DATE : 5 JANUARY 2026 */

import java.util.Scanner;

public class Speed
{
	public static void main (String [] args)
	{
		Scanner Objspeed = new Scanner (System.in);

		double distance, hour, minutes, seconds;
		double speedms, speedkmh;

		System.out.print("Input distance in meters : ");
		distance = Objspeed.nextInt();

		System.out.print("Input hour : ");
		hour = Objspeed.nextInt();

		System.out.print("Input minutes : ");
		minutes = Objspeed.nextInt();

		System.out.print("Input seconds : ");
		seconds = Objspeed.nextInt();

		speedms = distance / ((hour * 3600) + (minutes * 60) + seconds);
		speedkmh = (distance/1000) / (hour + (minutes / 60) + (seconds / 3600));

		System.out.println("Your speed in meters/second is " + speedms );
		System.out.println("Your speed in km/h is " + speedkmh );

	}
}