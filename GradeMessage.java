import java.util.Scanner;

public class GradeMessage
{
	public static void main (String [] args)
	{
		Scanner scanner = new Scanner (System.in);

		System.out.print("Enter a grade code (A, B, C, D, F): ");
		char grade = scanner.next().charAt(0);

		if (grade == 'A')
		{
			System.out.println("Excellent! Keep up the great work!");
		}
	}
}