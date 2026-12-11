package interpreter.model.stmt;

import interpreter.controller.Controller;
import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.*;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import interpreter.repository.Repository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WhileStmtTest {

    private static PrgState countDownFrom(int start) throws MyException, InterruptedException {
        IStmt program = new CompStmt(new VarDeclStmt("v", new IntType()),
                new CompStmt(new AssignStmt("v", new ValueExp(new IntValue(start))),
                        new WhileStmt(new RelationalExp(Relop.GREATER, new VarExp("v"), new ValueExp(new IntValue(0))),
                                new CompStmt(new PrintStmt(new VarExp("v")),
                                        new AssignStmt("v", new ArithExp(ArithOp.SUB, new VarExp("v"), new ValueExp(new IntValue(1))))))));
        PrgState state = PrgState.of(program);
        new Controller(new Repository(state, "test_log_while.txt")).allStep();
        return state;
    }

    @Test
    void zeroIterations() throws MyException, InterruptedException {
        PrgState state = countDownFrom(0);
        assertEquals(0, state.getOut().size());
        assertTrue(state.getExeStack().isEmpty());
    }

    @Test
    void oneIteration() throws MyException, InterruptedException {
        PrgState state = countDownFrom(1);
        assertEquals(1, state.getOut().size());
        assertEquals(new IntValue(1), state.getOut().get(0));
        assertEquals(new IntValue(0), state.getSymTable().lookup("v"));
    }

    @Test
    void severalIterations() throws MyException, InterruptedException {
        PrgState state = countDownFrom(3);
        assertEquals(3, state.getOut().size());
        assertEquals(new IntValue(3), state.getOut().get(0));
        assertEquals(new IntValue(2), state.getOut().get(1));
        assertEquals(new IntValue(1), state.getOut().get(2));
    }

    @Test
    void trueConditionPushesBodyOnTopOfTheLoop() throws MyException, InterruptedException {
        PrgState state = PrgState.of(new NopStmt());
        state.getExeStack().pop();
        IStmt body = new NopStmt();
        WhileStmt loop = new WhileStmt(new ValueExp(new interpreter.model.value.BoolValue(true)), body);
        loop.execute(state);
        assertEquals(body, state.getExeStack().pop());
        assertEquals(loop, state.getExeStack().pop());
    }

    @Test
    void nonBooleanConditionThrows() {
        PrgState state = PrgState.of(new NopStmt());
        WhileStmt loop = new WhileStmt(new ValueExp(new IntValue(1)), new NopStmt());
        assertThrows(StatementException.class, () -> loop.execute(state));
    }
}
