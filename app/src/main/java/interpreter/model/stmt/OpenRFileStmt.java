package interpreter.model.stmt;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.StringValue;
import interpreter.exceptions.StatementException;
import interpreter.exceptions.MyException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public record OpenRFileStmt(IExp exp) implements IStmt {
    @Override
    public PrgState execute(PrgState state) throws MyException {
        if (!(exp.eval(state.getSymTable()) instanceof StringValue(String fileName)))
            throw new StatementException("File name must be a string");
        if (state.getFileTable().isDefined(new StringValue(fileName)))
            throw new StatementException("File already opened");

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            state.getFileTable().put(new StringValue(fileName), reader);
        } catch (IOException e) {
            throw new StatementException("Error opening file: " + e.getMessage());
        }
        return state;
    }
}