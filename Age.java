import java.util.Scanner;

public class Age
{
	public static void main(String [] args)
	{
		Scanner obj = new Scanner (System.in);

		int age1, age2;

		System.out.print("Enter the first person's age : ");
		age1 = obj.nextInt();

		System.out.print("Enter the second person's age : ");
		age2 = obj.nextInt();

		if (age1 > age2)
		{
			System.out.println("The first person is older");
		}
		else
		{
			System.out.println("The second person is older");
		}
	}
}