package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.stmt.IStmt;
import interpreter.model.value.IntValue;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;
import interpreter.view.Examples;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ControllerTest {

    private static PrgState run(IStmt program) throws MyException {
        // Am adăugat al 4-lea parametru: new MyDictionary<>() pentru FileTable
        PrgState state = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(),
                program
        );

        // Am adăugat "test_log.txt" necesar noului Repository
        IRepository repo = new Repository(state, "test_log.txt");
        Controller controller = new Controller(repo);

        controller.allStep();
        return state;
    }

    @Test
    void example2PrintsEighteen() throws MyException {
        PrgState state = run(Examples.EX2);
        assertTrue(state.getExeStack().isEmpty());
        // Verificăm dacă rezultatul afișat este 18
        assertEquals(new IntValue(18), state.getOut().get(0));
    }
}