package interpreter.model.type;
import interpreter.model.value.RefValue;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class RefTypeTest {
    @Test
    void defaultValueIsNullAddressWithTheInnerType() {
        assertEquals(new RefValue(0, new IntType()), new RefType(new IntType()).defaultValue());
        assertEquals(new RefValue(0, new RefType(new IntType())),
                new RefType(new RefType(new IntType())).defaultValue());
    }

    @Test
    void equalsComparesNestedTypes() {
        assertEquals(new RefType(new RefType(new IntType())), new RefType(new RefType(new IntType())));
        assertNotEquals(new RefType(new IntType()), new RefType(new BoolType()));
        assertNotEquals(new RefType(new IntType()), new RefType(new RefType(new IntType())));
        assertNotEquals(new RefType(new IntType()), new IntType());
    }

    @Test
    void refValueHasTheMatchingRefType() {
        assertEquals(new RefType(new IntType()), new RefValue(3, new IntType()).getType());
    }

    @Test
    void toStringShowsNesting() {
        assertEquals("Ref(Ref(int))", new RefType(new RefType(new IntType())).toString());
        assertEquals("(1, int)", new RefValue(1, new IntType()).toString());
    }
}
