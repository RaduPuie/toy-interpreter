package interpreter.model;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.adt.*;
import interpreter.model.stmt.IStmt;
import interpreter.model.value.IValue;
import interpreter.model.value.StringValue;
import java.io.BufferedReader;
import java.util.Optional;

public class PrgState {
    private final IStack<IStmt> exeStack;
    private final IDictionary<String, IValue> symTable;
    private final IList<IValue> out;
    private final IDictionary<StringValue, BufferedReader> fileTable;
    private final IHeap heap;
    private final int id;
    private static int nextId = 1;

    private static synchronized int newId() { return nextId++; }

    public PrgState(IStack<IStmt> stk, IDictionary<String, IValue> symtbl, IList<IValue> ot,
                    IDictionary<StringValue, BufferedReader> fileTable, IHeap heap, IStmt prg) {
        this.exeStack = stk;
        this.symTable = symtbl;
        this.out = ot;
        this.fileTable = fileTable;
        this.heap = heap;
        this.id = newId();
        stk.push(prg);
    }

    public PrgState(IStack<IStmt> stk, IDictionary<String, IValue> symtbl, IList<IValue> ot,
                    IDictionary<StringValue, BufferedReader> fileTable, IStmt prg) {
        this(stk, symtbl, ot, fileTable, new MyHeap(), prg);
    }

    public static PrgState of(IStmt prg) {
        return new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyDictionary<>(), new MyHeap(), prg);
    }

    public IStack<IStmt> getExeStack() { return exeStack; }
    public IDictionary<String, IValue> getSymTable() { return symTable; }
    public IList<IValue> getOut() { return out; }

    public IDictionary<StringValue, BufferedReader> getFileTable() {
        return fileTable;
    }

    public IHeap getHeap() { return heap; }

    public int getId() { return id; }

    public boolean isNotCompleted() { return !exeStack.isEmpty(); }

    public Optional<PrgState> oneStep() throws MyException {
        if (exeStack.isEmpty())
            throw new StatementException("program state stack is empty");
        IStmt crtStmt = exeStack.pop();
        return crtStmt.execute(this);
    }

    @Override
    public String toString() {
        return "Id: " + id +
                "\nExeStack:\n" + exeStack +
                "\nSymTable:\n" + symTable +
                "\nOut:\n" + out +
                "\nFileTable:\n" + fileTable +
                "\nHeap:\n" + heap + "\n";
    }
}
