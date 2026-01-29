import java.util.Scanner;

public class college
{
	public static void main (String args [])
	{
		Scanner one = new Scanner (System.in);

		String college;
		int num;
		char code;
		double cgpa;
		boolean exce;

		System.out.print("COLLEGE : ");
		college = one.nextLine();

		System.out.print("CODE NUMBER : ");
		num = one.nextInt();

		System.out.print("COLLEGE CODE : ");
		code = one.next().charAt(0);

		System.out.print("CGPA :");
		cgpa = one.nextDouble();

		System.out.print("EXCELLENT? : ");
		exce = one.nextBoolean();
	}
}