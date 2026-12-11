package interpreter.model.stmt;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.IValue;
import interpreter.model.value.RefValue;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import java.util.Optional;

public record WriteHeapStmt(String varName, IExp exp) implements IStmt {
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {
        var symTable = state.getSymTable();
        var heap = state.getHeap();
        if (!symTable.isDefined(varName))
            throw new StatementException("wH: variable " + varName + " was not declared");
        if (!(symTable.lookup(varName) instanceof RefValue(int address, var locationType)))
            throw new StatementException("wH: variable " + varName + " is not of a reference type");
        if (!heap.isDefined(address))
            throw new StatementException("wH: address " + address + " is not in the heap");
        IValue val = exp.eval(symTable, heap);
        if (!val.getType().equals(locationType))
            throw new StatementException("wH: the type of " + exp + " (" + val.getType()
                    + ") does not match the location type of " + varName + " (" + locationType + ")");
        heap.update(address, val);
        return Optional.empty();
    }
    @Override public String toString() { return "wH(" + varName + ", " + exp + ")"; }
}
