package interpreter.model.stmt;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.*;
import interpreter.exceptions.StatementException;
import interpreter.exceptions.MyException;
import java.io.BufferedReader;
import java.io.IOException;

public record ReadFileStmt(IExp exp, String varName) implements IStmt {
    @Override
    public PrgState execute(PrgState state) throws MyException {
        if (!state.getSymTable().isDefined(varName))
            throw new StatementException("Variable not defined");
        if (!(state.getSymTable().lookup(varName).getType() instanceof interpreter.model.type.IntType))
            throw new StatementException("Variable must be int");

        if (!(exp.eval(state.getSymTable()) instanceof StringValue(String fileName)))
            throw new StatementException("File name must be a string");

        BufferedReader reader = state.getFileTable().lookup(new StringValue(fileName));

        try {
            String line = reader.readLine();
            int value = (line == null || line.isEmpty()) ? 0 : Integer.parseInt(line);
            state.getSymTable().update(varName, new IntValue(value));
        } catch (IOException e) {
            throw new StatementException("Error reading from file: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new StatementException("Cannot parse integer from file");
        }
        return state;
    }
}