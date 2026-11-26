package interpreter.model.exp;
import interpreter.model.adt.*;
import interpreter.model.value.*;
import interpreter.exceptions.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class LogicExpTest {
    private final IDictionary<String, IValue> symTable = new MyDictionary<>();
    private final IHeap heap = new MyHeap();

    @Test
    void testAndOperator() throws MyException {
        IExp e = new LogicExp(LogicOp.AND, new ValueExp(new BoolValue(true)), new ValueExp(new BoolValue(false)));
        assertEquals(new BoolValue(false), e.eval(symTable, heap));
    }

    @Test
    void testNonBooleanOperandThrows() {
        IExp e = new LogicExp(LogicOp.AND, new ValueExp(new IntValue(5)), new ValueExp(new BoolValue(true)));
        assertThrows(ExpressionException.class, () -> e.eval(symTable, heap));
    }
}