package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.model.value.IValue;
import interpreter.repository.IRepository;

import java.util.Map;
import java.util.Set;

public class Controller {
    private IRepository repo;
    private boolean displayFlag;

    public Controller(IRepository repo) {
        this.repo = repo;
        this.displayFlag = false;
    }

    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }

    public void setDisplayFlag(boolean displayFlag) {
        this.displayFlag = displayFlag;
    }

    private void collectGarbage(PrgState prg) {
        Set<Integer> roots = GarbageCollector.getAddrFromSymTable(prg.getSymTable().getContent().values());
        Map<Integer, IValue> heap = prg.getHeap().getContent();
        prg.getHeap().setContent(GarbageCollector.safeGarbageCollector(roots, heap));
    }

    public void allStep() throws MyException {
        PrgState prg = repo.getCrtPrg();

        try {
            repo.logPrgStateExec(prg);
            if (displayFlag) {
                System.out.println(prg.toString());
            }

            while (!prg.getExeStack().isEmpty()) {
                IStmt crtStmt = prg.getExeStack().pop();
                prg = crtStmt.execute(prg);
                repo.logPrgStateExec(prg);
                collectGarbage(prg);
                repo.logPrgStateExec(prg);

                if (displayFlag) {
                    System.out.println(prg.toString());
                }
            }
        } catch (MyException e) {
            System.out.println("Eroare de execuție: " + e.getMessage());
            throw e;
        }
    }
}
