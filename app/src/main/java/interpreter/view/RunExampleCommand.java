package interpreter.view;

import interpreter.exceptions.MyException;

public class RunExampleCommand extends Command {
    private final interpreter.controller.Controller ctr;

    public RunExampleCommand(String key, String desc, interpreter.controller.Controller ctr) {
        super(key, desc);
        this.ctr = ctr;
    }

    @Override
    public void execute() {
        try {
            ctr.allStep();
        } catch (MyException | InterruptedException e) {
            System.out.println("Eroare de execuție: " + e.getMessage());
        }
    }
}