package interpreter.model.adt;
import interpreter.exceptions.ADTException;
import interpreter.model.value.IValue;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MyHeap implements IHeap {
    private Map<Integer, IValue> map = new HashMap<>();
    private int nextFree = 1;

    @Override public synchronized int allocate(IValue value) {
        int address = nextFree++;
        map.put(address, value);
        return address;
    }

    @Override public synchronized IValue get(int address) throws ADTException {
        if (!isDefined(address)) throw new ADTException("address " + address + " is not in the heap");
        return map.get(address);
    }

    @Override public synchronized void update(int address, IValue value) throws ADTException {
        if (!isDefined(address)) throw new ADTException("address " + address + " is not in the heap");
        map.put(address, value);
    }

    @Override public synchronized boolean isDefined(int address) { return map.containsKey(address); }
    @Override public synchronized Map<Integer, IValue> getContent() { return Map.copyOf(map); }
    @Override public synchronized void setContent(Map<Integer, IValue> content) { this.map = new HashMap<>(content); }

    @Override public synchronized String toString() { return new TreeMap<>(map).toString(); }
}
