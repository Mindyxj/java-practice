import java.util.Scanner;

public class BMI
{
	public static void main (String [] args)
	{
		Scanner obj = new Scanner (System.in);

		double weight, height,bmi;
		String category;

		System.out.print("Enter weight (kg) : ");
		weight = obj.nextDouble();

		System.out.print("Enter height (m) : ");
		height = obj.nextDouble();

		bmi = weight / (height * height);

		if (bmi < 18.5)
			{ category = "Underweight"; }
		else if (bmi <= 24.9)
			{ category = "Healthy weight"; }
		else if (bmi <= 29.9)
			{ category = "Overweight"; }
		else
			{ category = "Obese"; }

		System.out.println("===================================================\n");
		System.out.println("Your BMI is : " + bmi );
		System.out.println("Weight Category : " + category );
	}
}