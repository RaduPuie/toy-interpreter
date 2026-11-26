package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.exp.VarExp;
import interpreter.model.type.BoolType;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeapStmtTest {

    private static PrgState stateWith(String var, interpreter.model.type.IType type) throws MyException {
        PrgState state = PrgState.of(new NopStmt());
        state.getExeStack().pop();
        new VarDeclStmt(var, type).execute(state);
        return state;
    }


    @Test
    void newAllocatesAndStoresTheAddress() throws MyException {
        PrgState state = stateWith("v", new RefType(new IntType()));
        new NewStmt("v", new ValueExp(new IntValue(20))).execute(state);
        assertEquals(new RefValue(1, new IntType()), state.getSymTable().lookup("v"));
        assertEquals(new IntValue(20), state.getHeap().get(1));
    }

    @Test
    void newOnUndeclaredVariableThrows() throws MyException {
        PrgState state = stateWith("x", new IntType());
        assertThrows(StatementException.class, () -> new NewStmt("v", new ValueExp(new IntValue(1))).execute(state));
    }

    @Test
    void newOnNonReferenceVariableThrows() throws MyException {
        PrgState state = stateWith("v", new IntType());
        assertThrows(StatementException.class, () -> new NewStmt("v", new ValueExp(new IntValue(1))).execute(state));
    }

    @Test
    void newWithWrongTypeThrows() throws MyException {
        PrgState state = stateWith("v", new RefType(new IntType()));
        assertThrows(StatementException.class, () -> new NewStmt("v", new ValueExp(new BoolValue(true))).execute(state));
        assertTrue(state.getHeap().getContent().isEmpty());
    }


    @Test
    void writeHeapUpdatesTheLocation() throws MyException {
        PrgState state = stateWith("v", new RefType(new IntType()));
        new NewStmt("v", new ValueExp(new IntValue(20))).execute(state);
        new WriteHeapStmt("v", new ValueExp(new IntValue(30))).execute(state);
        assertEquals(new IntValue(30), state.getHeap().get(1));
        assertEquals(new RefValue(1, new IntType()), state.getSymTable().lookup("v"));
    }

    @Test
    void writeHeapOnUndeclaredVariableThrows() throws MyException {
        PrgState state = stateWith("x", new IntType());
        assertThrows(StatementException.class, () -> new WriteHeapStmt("v", new ValueExp(new IntValue(1))).execute(state));
    }

    @Test
    void writeHeapOnNonReferenceThrows() throws MyException {
        PrgState state = stateWith("v", new IntType());
        assertThrows(StatementException.class, () -> new WriteHeapStmt("v", new ValueExp(new IntValue(1))).execute(state));
    }

    @Test
    void writeHeapOnAddressNotInHeapThrows() throws MyException {
        PrgState state = stateWith("v", new RefType(new IntType()));
        assertThrows(StatementException.class, () -> new WriteHeapStmt("v", new ValueExp(new IntValue(1))).execute(state));
    }

    @Test
    void writeHeapWithWrongTypeThrows() throws MyException {
        PrgState state = stateWith("v", new RefType(new IntType()));
        new NewStmt("v", new ValueExp(new IntValue(20))).execute(state);
        assertThrows(StatementException.class, () -> new WriteHeapStmt("v", new ValueExp(new BoolValue(false))).execute(state));
        assertEquals(new IntValue(20), state.getHeap().get(1));
    }

    @Test
    void varDeclOfRefTypeGetsNullAddress() throws MyException {
        PrgState state = stateWith("a", new RefType(new RefType(new BoolType())));
        assertEquals(new RefValue(0, new RefType(new BoolType())), state.getSymTable().lookup("a"));
    }
}
