package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.exp.VarExp;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class StatementsReturnEmptyTest {

    @Test
    void statementsOfA2ToA4ReturnEmpty() throws MyException {
        PrgState state = PrgState.of(new NopStmt());
        state.getExeStack().pop();

        assertEquals(Optional.empty(), new VarDeclStmt("v", new IntType()).execute(state));
        assertEquals(Optional.empty(), new AssignStmt("v", new ValueExp(new IntValue(1))).execute(state));
        assertEquals(Optional.empty(), new PrintStmt(new VarExp("v")).execute(state));
        assertEquals(Optional.empty(), new NopStmt().execute(state));
        assertEquals(Optional.empty(), new CompStmt(new NopStmt(), new NopStmt()).execute(state));
        assertEquals(Optional.empty(), new IfStmt(new ValueExp(new BoolValue(true)), new NopStmt(), new NopStmt()).execute(state));
        assertEquals(Optional.empty(), new WhileStmt(new ValueExp(new BoolValue(false)), new NopStmt()).execute(state));
        assertEquals(Optional.empty(), new VarDeclStmt("a", new RefType(new IntType())).execute(state));
        assertEquals(Optional.empty(), new NewStmt("a", new ValueExp(new IntValue(20))).execute(state));
        assertEquals(Optional.empty(), new WriteHeapStmt("a", new ValueExp(new IntValue(30))).execute(state));
    }
}
