package interpreter.repository;
import interpreter.model.PrgState;
import interpreter.exceptions.MyException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class Repository implements IRepository {
    private final List<PrgState> states;
    private final String logFilePath;

    public Repository(PrgState prgState, String logFilePath) {
        this.states = new ArrayList<>();
        this.states.add(prgState);
        this.logFilePath = logFilePath;
    }

    @Override
    public PrgState getCrtPrg() {
        return states.get(0);
    }

    @Override
    public void logPrgStateExec(PrgState state) throws MyException {
        try (PrintWriter logFile = new PrintWriter(new FileWriter(logFilePath, true))) {
            logFile.println("Id: " + state.getId());
            logFile.println("ExeStack:");
            logFile.println(state.getExeStack().toString());
            logFile.println("SymTable:");
            logFile.println(state.getSymTable().toString());
            logFile.println("Out:");
            logFile.println(state.getOut().toString());
            logFile.println("FileTable:");
            logFile.println(state.getFileTable().toString());
            logFile.println("Heap:");
            new TreeMap<>(state.getHeap().getContent())
                    .forEach((address, value) -> logFile.println(address + " --> " + value));
            logFile.println("----------------------------------");
        } catch (IOException e) {
            throw new MyException("Error writing to log file: " + e.getMessage());
        }
    }
}
