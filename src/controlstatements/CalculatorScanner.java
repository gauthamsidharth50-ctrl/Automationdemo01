package controlstatements;

import java.util.Scanner;

public class CalculatorScanner {

	public static void main(String[] args) {
		System.out.println("enter the operator: ");
		Scanner sc=new Scanner(System.in);
		String operator=sc.next();
		System.out.println("enter the numbers: ");
		int a = sc.nextInt();
		int b=sc.nextInt();
		switch(operator) {
		case "+":
			System.out.println("Addition= " + a+b);
			break;
		case "*":
			System.out.println("Multiplication= " + a*b);
			break;
		case "-":
			System.out.println("Subtraction= " + (a-b));
			break;
		case "/":
			System.out.println("Division= " + a/b);
			break;
		case "%":
			System.out.println("Modulus= " + a%b);						
			break;
		default:
			System.out.println("invalid operator");
		}
	}

}
