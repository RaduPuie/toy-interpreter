package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.IValue;
import interpreter.model.value.StringValue;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Optional;

public record CloseRFileStmt(IExp exp) implements IStmt {
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {
        IValue val = exp.eval(state.getSymTable(), state.getHeap());

        if (!(val instanceof StringValue stringVal)) {
            throw new StatementException("File name must be string");
        }
        String fileName = stringVal.getVal();

        if (!state.getFileTable().isDefined(new StringValue(fileName))) {
            throw new StatementException("File is not open");
        }

        BufferedReader reader = state.getFileTable().lookup(new StringValue(fileName));
        try {
            reader.close();
            state.getFileTable().remove(new StringValue(fileName));
        } catch (IOException e) {
            throw new StatementException("Error closing file: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public String toString() {
        return "close(" + exp.toString() + ")";
    }
}