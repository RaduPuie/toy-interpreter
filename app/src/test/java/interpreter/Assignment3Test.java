package interpreter;

import interpreter.exceptions.ExpressionException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.RelationalExp;
import interpreter.model.exp.Relop;
import interpreter.model.exp.ValueExp;
import interpreter.model.stmt.CloseRFileStmt;
import interpreter.model.stmt.IStmt;
import interpreter.model.stmt.OpenRFileStmt;
import interpreter.model.stmt.ReadFileStmt;
import interpreter.model.type.StringType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class Assignment3Test {

    @Test
    void testStringTypeAndValue() {
        StringType type = new StringType();
        assertEquals(new StringValue(""), type.defaultValue());

        StringValue v1 = new StringValue("test");
        StringValue v2 = new StringValue("test");
        assertEquals(v1, v2);
        assertEquals(v1.hashCode(), v2.hashCode());
    }

    @Test
    void testRelationalExp() throws Exception {
        MyDictionary<String, interpreter.model.value.IValue> symTable = new MyDictionary<>();

        RelationalExp less = new RelationalExp(Relop.LESS, new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5)));
        assertEquals(new BoolValue(true), less.eval(symTable));

        RelationalExp greater = new RelationalExp(Relop.GREATER, new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5)));
        assertEquals(new BoolValue(false), greater.eval(symTable));

        RelationalExp errorExp = new RelationalExp(Relop.LESS, new ValueExp(new BoolValue(true)), new ValueExp(new IntValue(5)));
        assertThrows(ExpressionException.class, () -> errorExp.eval(symTable));
    }

    @Test
    void testFileStatementsWithTempDir(@TempDir Path tempDir) throws Exception {
        Path tempFile = tempDir.resolve("test_temp.in");
        Files.writeString(tempFile, "15\n");

        IStmt dummy = new OpenRFileStmt(new ValueExp(new StringValue(tempFile.toString())));
        PrgState state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyDictionary<>(), dummy);
        state.getSymTable().put("varc", new IntValue(0));

        IStmt open = new OpenRFileStmt(new ValueExp(new StringValue(tempFile.toString())));
        open.execute(state);
        assertTrue(state.getFileTable().isDefined(new StringValue(tempFile.toString())));

        IStmt read = new ReadFileStmt(new ValueExp(new StringValue(tempFile.toString())), "varc");
        read.execute(state);
        assertEquals(new IntValue(15), state.getSymTable().lookup("varc"));

        IStmt close = new CloseRFileStmt(new ValueExp(new StringValue(tempFile.toString())));
        close.execute(state);
        assertFalse(state.getFileTable().isDefined(new StringValue(tempFile.toString())));
    }
}