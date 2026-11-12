package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AssignStmtTest {

    @Test
    void testExecute() throws MyException {
        // 1. Definim programul: int v; v = 5;
        IStmt varDecl = new VarDeclStmt("v", new IntType());
        IStmt assign = new AssignStmt("v", new ValueExp(new IntValue(5)));
        IStmt program = new CompStmt(varDecl, assign);

        // 2. Creăm starea programului (cu parametrul FileTable inclus)
        PrgState state = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyDictionary<>(), // NOU: FileTable-ul gol pentru Tema 3
                program
        );

        // 3. Executăm instrucțiunile manual
        state = varDecl.execute(state); // creează variabila 'v'
        state = assign.execute(state);  // îi asignează valoarea 5

        // 4. Verificăm dacă rezultatul este cel așteptat
        assertTrue(state.getSymTable().isDefined("v"));
        assertEquals(new IntValue(5), state.getSymTable().lookup("v"));
    }
}