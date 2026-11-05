package interpreter.model.adt;
import interpreter.exceptions.ADTException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MyStackTest {
    @Test
    void testPushAndPopLIFO() throws ADTException {
        IStack<Integer> stack = new MyStack<>();
        stack.push(10);
        stack.push(20);
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
    }

    @Test
    void testPopEmptyStackThrows() {
        IStack<Integer> stack = new MyStack<>();
        assertThrows(ADTException.class, stack::pop);
    }
}