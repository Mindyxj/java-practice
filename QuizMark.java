import  java.util.Scanner;

public class QuizMark
{
	public static void main (String [] args)
	{
		Scanner obj = new Scanner (System.in);

		System.out.print("Enter Quiz 1 mark : ");
		double mark1 = obj.nextInt();

		System.out.print("Enter Quiz 2 mark : ");
		double mark2 = obj.nextInt();

		double average = (mark1 + mark2) / 2;

		System.out.println("Average mark : " + average);

		if (average > 70)
		{
			System.out.println("Good, you're GREAT");
		}
	}
}