

public class InputDTO {
	private final double number1;
	private final char operator;
	private final double number2;
	public InputDTO(double number1, char operator, double number2) {
		super();
		this.number1 = number1;
		this.operator = operator;
		this.number2 = number2;
	}
	public double getNumber1() {return number1;}
	public char getOperator() {return operator;}
	public double getNumber2() {return number2;}
}
