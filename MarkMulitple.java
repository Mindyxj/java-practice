import java.util.Scanner;

public class MarkMulitple
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner (System.in);

		double sub1, sub2, sub3, average;
		char Grade = '0';

		System.out.print("Enter Subject 1 Mark : ");
		sub1 = sc.nextDouble ();

		System.out.print("Enter Subject 2 Mark : ");
		sub2 = sc.nextDouble ();

		System.out.print("Enter Subject 3 Mark : ");
		sub3 = sc.nextDouble ();

		average = (sub1 + sub2 + sub3)/3;
		System.out.println("Your average mark for 3 subject is " + average);

		if (average > 80)
			{Grade ='A';}
		else if (average >=70)
			{Grade ='B';}
		else if (average >= 50)
			{Grade ='C';}
		else if (average >= 40)
			{Grade ='D';}
		else
			{Grade ='F';}

		System.out.println("Your grade is " + Grade );
	}
}