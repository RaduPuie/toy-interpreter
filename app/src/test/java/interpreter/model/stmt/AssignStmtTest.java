package interpreter.model.stmt;
import interpreter.model.PrgState;
import interpreter.model.adt.*;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.IntValue;
import interpreter.exceptions.StatementException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AssignStmtTest {
    @Test
    void testAssignToUndeclaredVariableThrows() {
        PrgState state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new NopStmt());
        IStmt stmt = new AssignStmt("x", new ValueExp(new IntValue(10)));

        // x nu este declarat în symTable
        var ex = assertThrows(StatementException.class, () -> stmt.execute(state));
        assertTrue(ex.getMessage().contains("not declared"));
    }
}