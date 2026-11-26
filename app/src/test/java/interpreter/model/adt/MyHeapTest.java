package interpreter.model.adt;
import interpreter.exceptions.ADTException;
import interpreter.model.value.IntValue;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MyHeapTest {
    @Test
    void addressesStartAtOneAndIncrease() {
        IHeap heap = new MyHeap();
        assertEquals(1, heap.allocate(new IntValue(10)));
        assertEquals(2, heap.allocate(new IntValue(20)));
        assertEquals(3, heap.allocate(new IntValue(30)));
        assertFalse(heap.isDefined(0));
    }

    @Test
    void getAndUpdate() throws ADTException {
        IHeap heap = new MyHeap();
        int a = heap.allocate(new IntValue(10));
        assertEquals(new IntValue(10), heap.get(a));
        heap.update(a, new IntValue(11));
        assertEquals(new IntValue(11), heap.get(a));
    }

    @Test
    void missingAddressThrows() {
        IHeap heap = new MyHeap();
        var ex = assertThrows(ADTException.class, () -> heap.get(7));
        assertEquals("address 7 is not in the heap", ex.getMessage());
        assertThrows(ADTException.class, () -> heap.update(0, new IntValue(1)));
    }

    @Test
    void addressesAreNotReusedAfterGarbageCollection() {
        IHeap heap = new MyHeap();
        heap.allocate(new IntValue(10));
        heap.setContent(new java.util.HashMap<>());
        assertEquals(2, heap.allocate(new IntValue(20)));
    }

    @Test
    void toStringIsSortedByAddress() {
        IHeap heap = new MyHeap();
        for (int i = 1; i <= 20; i++) heap.allocate(new IntValue(i));
        assertTrue(heap.toString().startsWith("{1=1, 2=2, 3=3"));
    }

    @Test
    void getContentIsAReadOnlyCopy() {
        IHeap heap = new MyHeap();
        heap.allocate(new IntValue(10));
        assertThrows(UnsupportedOperationException.class, () -> heap.getContent().put(5, new IntValue(1)));
        assertFalse(heap.isDefined(5));
    }
}
