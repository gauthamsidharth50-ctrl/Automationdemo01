package controlstatements;

public class Calculator {

	public static void main(String[] args) {
		String operator="+";
		int a=10,b=15;
		switch(operator) {
		case "+":
			System.out.println(a+b);
			break;
		case "*":
			System.out.println(a*b);
			break;
		case "-":
			System.out.println(a-b);
			break;
		case "/":
			System.out.println(a/b);
			break;
		case "%":
			System.out.println(a%b);						
			break;
		default:
			System.out.println("invalid operator");
		}
			
	}

}
