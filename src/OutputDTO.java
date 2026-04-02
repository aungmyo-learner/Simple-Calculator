

public class OutputDTO {
	private final double number1;
	private final char operator;
	private final double number2;
	private final double answer;
	public OutputDTO(double number1, char operator, double number2, double answer) {
		this.number1 = number1;
		this.operator = operator;
		this.number2 = number2;
		this.answer = answer;
	}
	public double getNumber1() {return number1;}
	public char getOperator() {return operator;}
	public double getNumber2() {return number2;}
	public double getAnswer() {return answer;}
}
