import java.util.Scanner;

public class OperatorSum
{
	public static void main(String []args)
	{
		Scanner myObj = new Scanner (System.in);

		double num1, num2, sum;

		System.out.print("Enter first decimal number : ");
		num1 = myObj.nextDouble();

		System.out.print("Enter second decimal number : ");
		num2 = myObj.nextDouble();

		sum = num1 + num2;

		System.out.println("Sum of two numbers: " + sum);
	}
}