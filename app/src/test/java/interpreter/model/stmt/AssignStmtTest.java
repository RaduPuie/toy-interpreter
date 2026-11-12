package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AssignStmtTest {

    @Test
    void testExecute() throws MyException {
        IStmt varDecl = new VarDeclStmt("v", new IntType());
        IStmt assign = new AssignStmt("v", new ValueExp(new IntValue(5)));
        IStmt program = new CompStmt(varDecl, assign);

        PrgState state = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                program
        );

        state = varDecl.execute(state);
        state = assign.execute(state);

        assertTrue(state.getSymTable().isDefined("v"));
        assertEquals(new IntValue(5), state.getSymTable().lookup("v"));
    }
}