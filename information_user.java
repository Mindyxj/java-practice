/* NAME : MINDY TAN XIN JAY
MATRIC NO : MS2517203276
CLASS : F14
DATE : 5 JANUARY 2026 */

import java.util.Scanner; //import scanner

public class information_user //class name
{
	public static void main (String [] args) //main method
	{
		Scanner ObjInfor = new Scanner (System.in); //scanner object

		double maxHeart, target1 , target2, BMI;

		//prompt user
		System.out.print("Enter Name : ");
		String name = ObjInfor.nextLine();

		System.out.print("Enter Age : ");
		int age = ObjInfor.nextInt();

		System.out.print("Enter Height in metre : ");
		double height = ObjInfor.nextDouble();

		System.out.print("Enter Weight in Kilogram : ");
		int weight = ObjInfor.nextInt();

		//calculation
		maxHeart = 220 - age;
		target1 = 0.5 * maxHeart;
		target2 = 0.85 * maxHeart;
		BMI = weight / (height*height);

		//display output
		System.out.println("\n======================================================");
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Maximum Heart Rate : " + maxHeart + " bpm");
		System.out.println("Target Heart Rate : " + target1 +" to " + target2);
		System.out.println("BMI : " + BMI + "\n");
	}
}