import java.util.Scanner;

public class multiplication
{
	public static void main (String args [])
	{
		Scanner multi = new Scanner (System.in);

		System.out.print("First number : ");
		int int1 = multi.nextInt();

		System.out.print("Second number : ");
		int int2 = multi.nextInt();

		System.out.print("Third number : ");
		int int3 = multi.nextInt();

		int mul = int1* int2* int3;

		System.out.println("The multiplication of the three number entered is " + mul );
	}
}