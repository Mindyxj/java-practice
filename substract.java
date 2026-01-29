import java.util.Scanner;

public class substract
{
	public static void main (String args [])
	{
		Scanner Obj = new Scanner (System.in);

		double num1, num2, sub;

		System.out.print("First number : ");
		num1 = Obj.nextDouble();

		System.out.print("Second number : ");
		num2 = Obj.nextDouble();

		sub = num1 - num2;

		System.out.println("The substraction of two numbers entered is " + sub );
	}
}