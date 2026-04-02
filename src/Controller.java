

public class Controller {
	private final Service service;
	private final Presentation userInterface;
	public Controller(Service service, Presentation userInterface) {
		this.service = service;
		this.userInterface = userInterface;
	}
	void control() {
		char cmd;
		InputDTO input = null;
		OutputDTO output = null;
		while(true) {
			input = userInterface.askUser();
			output = service.operation(input);
			userInterface.showResult(output);
			cmd = userInterface.readValidCommand();
			if(cmd == '0')break;
		}
	}
}
