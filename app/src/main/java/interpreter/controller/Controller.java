package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.repository.IRepository;

public class Controller {
    private IRepository repo;
    private boolean displayFlag;

    // Constructorul 1 (pentru teste)
    public Controller(IRepository repo) {
        this.repo = repo;
        this.displayFlag = false;
    }

    // Constructorul 2 (pentru Main.java, cel care rezolvă eroarea ta curentă)
    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }

    public void setDisplayFlag(boolean displayFlag) {
        this.displayFlag = displayFlag;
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