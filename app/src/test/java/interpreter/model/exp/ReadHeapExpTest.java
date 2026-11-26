package interpreter.model.exp;
import interpreter.model.adt.*;
import interpreter.model.type.IntType;
import interpreter.model.value.*;
import interpreter.exceptions.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ReadHeapExpTest {
    private final IDictionary<String, IValue> symTable = new MyDictionary<>();
    private final IHeap heap = new MyHeap();

    @Test
    void readsTheValueAtTheAddress() throws MyException {
        int a = heap.allocate(new IntValue(20));
        symTable.put("v", new RefValue(a, new IntType()));
        assertEquals(new IntValue(20), new ReadHeapExp(new VarExp("v")).eval(symTable, heap));
    }

    @Test
    void nestedRead() throws MyException {
        int a1 = heap.allocate(new IntValue(20));
        int a2 = heap.allocate(new RefValue(a1, new IntType()));
        symTable.put("a", new RefValue(a2, new interpreter.model.type.RefType(new IntType())));
        assertEquals(new IntValue(20), new ReadHeapExp(new ReadHeapExp(new VarExp("a"))).eval(symTable, heap));
    }

    @Test
    void nonReferenceThrows() {
        IExp e = new ReadHeapExp(new ValueExp(new IntValue(5)));
        assertThrows(ExpressionException.class, () -> e.eval(symTable, heap));
    }

    @Test
    void addressNotInHeapThrows() {
        symTable.put("v", new RefValue(0, new IntType()));
        IExp e = new ReadHeapExp(new VarExp("v"));
        var ex = assertThrows(ExpressionException.class, () -> e.eval(symTable, heap));
        assertTrue(ex.getMessage().contains("address 0 is not in the heap"));
    }
}
