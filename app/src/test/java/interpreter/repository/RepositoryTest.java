package interpreter.repository;

import interpreter.model.PrgState;
import interpreter.model.stmt.NopStmt;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {

    @Test
    void holdsOnlyTheMainProgramAtTheStart() {
        PrgState main = PrgState.of(new NopStmt());
        IRepository repo = new Repository(main, "test_log_repo.txt");
        assertEquals(List.of(main), repo.getPrgList());
    }

    @Test
    void getAndSetWorkWithCopiesOfTheList() {
        PrgState main = PrgState.of(new NopStmt());
        PrgState other = PrgState.of(new NopStmt());
        IRepository repo = new Repository(main, "test_log_repo.txt");

        repo.getPrgList().add(other);
        assertEquals(1, repo.getPrgList().size());

        List<PrgState> list = new ArrayList<>(List.of(main, other));
        repo.setPrgList(list);
        list.clear();
        assertEquals(List.of(main, other), repo.getPrgList());
    }
}
