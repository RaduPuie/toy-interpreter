package interpreter.repository;
import interpreter.model.PrgState;
import java.util.List;
import java.util.ArrayList;

public class Repository implements IRepository {
    private final List<PrgState> states = new ArrayList<>();

    public Repository(PrgState prgState) {
        states.add(prgState);
    }

    @Override
    public PrgState getCrtPrg() {
        return states.getFirst();
    }
}