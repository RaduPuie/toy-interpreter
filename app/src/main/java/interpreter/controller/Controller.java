package interpreter.controller;
import interpreter.repository.IRepository;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;

public class Controller {
    private final IRepository repo;
    private final boolean displayFlag;

    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }

    public PrgState oneStep(PrgState state) throws MyException {
        var stack = state.getExeStack();
        if (stack.isEmpty()) throw new StatementException("program state stack is empty");
        IStmt crtStmt = stack.pop();
        return crtStmt.execute(state);
    }

    private void display(PrgState prg) {
        if (displayFlag) {
            System.out.println(prg.toString());
            System.out.println("--------------------------------------------------");
        }
    }

    public void allStep() throws interpreter.exceptions.MyException {
        interpreter.model.PrgState state = repo.getCrtPrg();
        repo.logPrgStateExec(state);

        while (!state.getExeStack().isEmpty()) {
            oneStep(state);
            repo.logPrgStateExec(state);
        }
    }
}