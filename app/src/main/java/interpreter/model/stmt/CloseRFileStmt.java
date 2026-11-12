package interpreter.model.stmt;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.StringValue;
import interpreter.exceptions.StatementException;
import interpreter.exceptions.MyException;
import java.io.BufferedReader;
import java.io.IOException;

public record CloseRFileStmt(IExp exp) implements IStmt {
    @Override
    public PrgState execute(PrgState state) throws MyException {
        if (!(exp.eval(state.getSymTable()) instanceof StringValue(String fileName)))
            throw new StatementException("File name must be string");

        BufferedReader reader = state.getFileTable().lookup(new StringValue(fileName));
        try {
            reader.close();
            state.getFileTable().remove(new StringValue(fileName));
        } catch (IOException e) {
            throw new StatementException("Error closing file: " + e.getMessage());
        }
        return state;
    }
}