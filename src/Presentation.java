

import java.util.Scanner;

public class Presentation {
	private final Scanner sc;
	public Presentation(Scanner sc) {
		this.sc = sc;
	}
	InputDTO askUser() {
		System.out.println("Enter the number.");
		double number1 = Double.parseDouble(sc.nextLine());
		char operator;
		while(true) {
			System.out.println("Select Operator");
			System.out.println("+");
			System.out.println("-");
			System.out.println("*");
			System.out.println("/");
			System.out.println("%");
			operator = sc.nextLine().charAt(0);
			if(operator == '+' || operator == '-' || operator == '*' || operator == '/' || operator == '%')
				break;
		}
		System.out.println("Enter the number.");
		double number2 = Integer.parseInt(sc.nextLine());
		return new InputDTO(number1, operator, number2);
	}
	void showResult(OutputDTO output){
		char operator = output.getOperator();
		if((output.getOperator() == '/' || output.getOperator() == '%') && output.getNumber2() ==0) {
			System.out.println("Can divisble by zero.");
		}else {
			System.out.println(output.getNumber1() + " " + operator + " " + output.getNumber2() + " = " + output.getAnswer());
		}
	}
	char readValidCommand() {
        while (true) {
            System.out.println("1. Continue or 0. Stop");
            char cmd = sc.nextLine().charAt(0);
            if (cmd == '1' || cmd == '0') {
                return cmd;
            }
        }
    }
}
