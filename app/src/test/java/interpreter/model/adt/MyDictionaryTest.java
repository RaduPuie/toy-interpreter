package interpreter.model.adt;
import interpreter.exceptions.ADTException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MyDictionaryTest {
    @Test
    void testPutAndLookup() throws ADTException {
        IDictionary<String, Integer> dict = new MyDictionary<>();
        dict.put("v", 5);
        assertEquals(5, dict.lookup("v"));
        dict.update("v", 10);
        assertEquals(10, dict.lookup("v"));
    }

    @Test
    void testLookupMissingKeyThrows() {
        IDictionary<String, Integer> dict = new MyDictionary<>();
        assertThrows(ADTException.class, () -> dict.lookup("missing"));
    }

    @Test
    void copyHasTheSameEntriesButIsIndependent() throws ADTException {
        IDictionary<String, Integer> dict = new MyDictionary<>();
        dict.put("v", 5);
        IDictionary<String, Integer> copy = dict.copy();
        assertNotSame(dict, copy);
        assertEquals(5, copy.lookup("v"));
        copy.update("v", 32);
        assertEquals(5, dict.lookup("v"));
    }
}
