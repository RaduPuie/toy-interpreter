package interpreter;

import interpreter.controller.Controller;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.stmt.IStmt;
import interpreter.model.stmt.NopStmt;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Assignment3Test {

    @Test
    void testProgramStateInitializationAndExecution() throws MyException {
        // Folosim un program de bază (NopStmt - No Operation) pentru a valida arhitectura
        IStmt program = new NopStmt();

        // Inițializăm starea programului cu toți cei 4 parametri (inclusiv noul FileTable din Tema 3)
        PrgState state = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(), // NOU: Tabela de fișiere adăugată pentru Tema 3
                program
        );

        // Inițializăm repository-ul cu un fișier temporar de log
        IRepository repo = new Repository(state, "test_log_assignment3.txt");

        // Inițializăm controller-ul și rulăm toți pașii
        Controller controller = new Controller(repo);
        controller.allStep();

        // Dacă execuția s-a terminat cu succes, stiva de instrucțiuni trebuie să fie goală
        assertTrue(state.getExeStack().isEmpty(), "Stiva de execuție trebuie să fie goală la final!");
    }
}