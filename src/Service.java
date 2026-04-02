

public class Service {
	OutputDTO operation(InputDTO input) {
		return operate(input.getNumber1(), input.getOperator(), input.getNumber2());
	}
	private OutputDTO operate(double number1, char operator, double number2) {
		OutputDTO output = null;
		boolean rightOperator = checkOperator(operator);
		double answer =0;
		if(rightOperator) {
			switch(operator) {
			case '+':
				answer = number1 + number2;
				break;
			case '-':
				answer = number1 - number2;
				break;
			case '*':
				answer = number1 * number2;
				break;
			case '/':
				if(number2 != 0) answer = number1 / number2;
				break;
			case '%':
				if(number2 != 0) answer = number1 % number2;
				break;
			}
			output = new OutputDTO(number1, operator, number2, answer);
		}
		return output;
	}
	private boolean checkOperator(char operator) {
		return operator =='+' || operator =='-' || operator =='*' || operator =='/' || operator =='%';
	}
}
