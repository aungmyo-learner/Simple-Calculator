

import java.util.Scanner;

public class SimpleCalculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Service service =  new Service();
		Presentation userInterface = new Presentation(sc);
		Controller controller = new Controller(service, userInterface);
		controller.control();
		sc.close();
	}
}