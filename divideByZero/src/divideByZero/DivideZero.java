package divideByZero;

import java.util.Scanner;

public class DivideZero {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		try {
			System.out.print("Enter the first number: ");
			double number1 = input.nextInt();
			System.out.print("Enter the second number: ");
			double number2 = input.nextInt();
			double result = number1 / number2;
			if (String.valueOf(result).equals("Infinity")) {
				throw new Exception();
			}
			System.out.println(result);
		} catch (Exception e) {
			System.out.println("Exception caught: Division By Zero!");
		} finally {
			input.close();
		}

	}

}
