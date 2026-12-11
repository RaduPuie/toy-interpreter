package interpreter;

import interpreter.controller.Controller;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import interpreter.repository.Repository;
import interpreter.view.Examples;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Assignment4Test {

    private static PrgState run(IStmt program) throws MyException, InterruptedException {
        PrgState state = PrgState.of(program);
        new Controller(new Repository(state, "test_log_a4.txt")).allStep();
        assertTrue(state.getExeStack().isEmpty());
        return state;
    }

    @Test
    void ex6PrintsTheReferences() throws MyException, InterruptedException {
        PrgState state = run(Examples.EX6);
        assertEquals(new RefValue(1, new IntType()), state.getOut().get(0));
        assertEquals(new RefValue(2, new RefType(new IntType())), state.getOut().get(1));
        assertEquals(java.util.Map.of(1, new IntValue(20), 2, new RefValue(1, new IntType())),
                state.getHeap().getContent());
        assertEquals(new RefValue(1, new IntType()), state.getSymTable().lookup("v"));
        assertEquals(new RefValue(2, new RefType(new IntType())), state.getSymTable().lookup("a"));
    }

    @Test
    void ex7ReadsThroughTheHeap() throws MyException, InterruptedException {
        PrgState state = run(Examples.EX7);
        assertEquals(new IntValue(20), state.getOut().get(0));
        assertEquals(new IntValue(25), state.getOut().get(1));
        assertEquals(java.util.Map.of(1, new IntValue(20), 2, new RefValue(1, new IntType())),
                state.getHeap().getContent());
    }

    @Test
    void ex8WritesToTheHeap() throws MyException, InterruptedException {
        PrgState state = run(Examples.EX8);
        assertEquals(new IntValue(20), state.getOut().get(0));
        assertEquals(new IntValue(35), state.getOut().get(1));
        assertEquals(java.util.Map.of(1, new IntValue(30)), state.getHeap().getContent());
        assertEquals(new RefValue(1, new IntType()), state.getSymTable().lookup("v"));
    }

    @Test
    void ex9Prints20WithTheSafeGarbageCollector() throws MyException, InterruptedException {
        PrgState state = run(Examples.EX9);
        assertEquals(1, state.getOut().size());
        assertEquals(new IntValue(20), state.getOut().get(0));
    }

    @Test
    void ex10WhileCountsDown() throws MyException, InterruptedException {
        PrgState state = run(Examples.EX10);
        assertEquals("[4, 3, 2, 1, 0]", state.getOut().toString());
    }

    @Test
    void garbageIsRemovedAfterEachStep() throws MyException, InterruptedException {
        IStmt program = new interpreter.model.stmt.CompStmt(
                new interpreter.model.stmt.VarDeclStmt("v", new RefType(new IntType())),
                new interpreter.model.stmt.CompStmt(
                        new interpreter.model.stmt.NewStmt("v", new interpreter.model.exp.ValueExp(new IntValue(20))),
                        new interpreter.model.stmt.CompStmt(
                                new interpreter.model.stmt.NewStmt("v", new interpreter.model.exp.ValueExp(new IntValue(30))),
                                new interpreter.model.stmt.PrintStmt(new interpreter.model.exp.ReadHeapExp(new interpreter.model.exp.VarExp("v"))))));
        PrgState state = run(program);
        assertFalse(state.getHeap().isDefined(1));
        assertEquals(new IntValue(30), state.getHeap().get(2));
    }
}
