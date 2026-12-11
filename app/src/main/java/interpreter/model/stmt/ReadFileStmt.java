package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.type.IntType;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Optional;

public record ReadFileStmt(IExp exp, String varName) implements IStmt {
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException {
        if (!state.getSymTable().isDefined(varName)) {
            throw new StatementException("Variable not defined: " + varName);
        }
        if (!state.getSymTable().lookup(varName).getType().equals(new IntType())) {
            throw new StatementException("Variable must be of type int: " + varName);
        }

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
            String line = reader.readLine();
            int intVal;
            if (line == null || line.isEmpty()) {
                intVal = 0;
            } else {
                intVal = Integer.parseInt(line);
            }
            state.getSymTable().put(varName, new IntValue(intVal));
        } catch (IOException e) {
            throw new StatementException("Error reading from file: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public String toString() {
        return "read(" + exp.toString() + ", " + varName + ")";
    }
}