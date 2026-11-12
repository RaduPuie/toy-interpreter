package interpreter.view;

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
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}