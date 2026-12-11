package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyStack;
import interpreter.model.stmt.NopStmt;
import interpreter.model.type.IntType;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import interpreter.repository.IRepository;
import interpreter.repository.Repository;
import interpreter.view.Examples;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SchedulerTest {

    @Test
    void removeCompletedPrgKeepsOnlyTheRunningStates() throws MyException {
        PrgState running = PrgState.of(new NopStmt());
        PrgState completed = PrgState.of(new NopStmt());
        completed.oneStep();
        Controller controller = new Controller(new Repository(running, "test_log_scheduler.txt"));

        List<PrgState> result = controller.removeCompletedPrg(new ArrayList<>(List.of(running, completed)));

        assertEquals(List.of(running), result);
    }

    @Test
    void ex11GivesTheResultOfSection14() throws MyException, InterruptedException {
        PrgState main = PrgState.of(Examples.EX11);
        IRepository repo = new Repository(main, "test_log_scheduler.txt");
        new Controller(repo).allStep();

        PrgState child = repo.getPrgList().stream()
                .filter(p -> p.getId() != main.getId())
                .findFirst().orElseThrow();

        assertEquals(new IntValue(10), main.getSymTable().lookup("v"));
        assertEquals(new RefValue(1, new IntType()), main.getSymTable().lookup("a"));
        assertEquals(new IntValue(32), child.getSymTable().lookup("v"));
        assertEquals(new RefValue(1, new IntType()), child.getSymTable().lookup("a"));
        assertEquals(Map.of(1, new IntValue(30)), main.getHeap().getContent());

        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < main.getOut().size(); i++) {
            out.add(((IntValue) main.getOut().get(i)).val());
        }
        out.sort(null);
        assertEquals(List.of(10, 30, 30, 32), out);
    }

    @Test
    void aLocationReachableOnlyFromAChildSymTableIsKept() throws MyException {
        PrgState main = PrgState.of(new NopStmt());
        int childAddress = main.getHeap().allocate(new IntValue(7));
        int garbageAddress = main.getHeap().allocate(new IntValue(8));

        MyDictionary<String, IValue> childSymTable = new MyDictionary<>();
        childSymTable.put("b", new RefValue(childAddress, new IntType()));
        PrgState child = new PrgState(new MyStack<>(), childSymTable, main.getOut(),
                main.getFileTable(), main.getHeap(), new NopStmt());

        Controller controller = new Controller(new Repository(main, "test_log_scheduler.txt"));
        controller.collectGarbage(List.of(main, child));

        assertTrue(main.getHeap().isDefined(childAddress));
        assertFalse(main.getHeap().isDefined(garbageAddress));
    }
}
