package interpreter;

import interpreter.controller.Controller;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.RelationalExp;
import interpreter.model.exp.Relop;
import interpreter.model.exp.ValueExp;
import interpreter.model.exp.VarExp;
import interpreter.model.stmt.*;
import interpreter.model.type.IntType;
import interpreter.model.type.StringType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Assignment3Test {

    @Test
    void testRelationalExpression() throws MyException, InterruptedException {
        RelationalExp exp = new RelationalExp(
                Relop.LESS,
                new ValueExp(new IntValue(3)),
                new ValueExp(new IntValue(5))
        );

        MyDictionary<String, interpreter.model.value.IValue> symTable = new MyDictionary<>();

        assertEquals(new BoolValue(true), exp.eval(symTable, new MyHeap()));
    }

    @Test
    void testFileStatements() throws MyException, InterruptedException {
        IStmt program = new CompStmt(new VarDeclStmt("varf", new StringType()),
                new CompStmt(new AssignStmt("varf", new ValueExp(new StringValue("test.in"))),
                        new CompStmt(new OpenRFileStmt(new VarExp("varf")),
                                new CompStmt(new VarDeclStmt("varc", new IntType()),
                                        new CompStmt(new ReadFileStmt(new VarExp("varf"), "varc"),
                                                new CloseRFileStmt(new VarExp("varf")))))));

        PrgState state = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                program
        );

        IRepository repo = new Repository(state, "test_log_file_stmt.txt");
        Controller controller = new Controller(repo);

        controller.allStep();

        assertTrue(state.getExeStack().isEmpty());
        assertTrue(state.getSymTable().isDefined("varc"));
    }
}