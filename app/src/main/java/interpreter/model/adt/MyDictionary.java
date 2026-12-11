package interpreter.model.adt;
import interpreter.exceptions.ADTException;
import java.util.HashMap;
import java.util.Map;

public class MyDictionary<K, V> implements IDictionary<K, V> {
    private final Map<K, V> map = new HashMap<>();

    @Override public synchronized boolean isDefined(K key) { return map.containsKey(key); }
    @Override public synchronized void put(K key, V value) { map.put(key, value); }

    @Override public synchronized V lookup(K key) throws ADTException {
        if (!isDefined(key)) throw new ADTException("Key " + key + " is not defined.");
        return map.get(key);
    }

    @Override public synchronized void update(K key, V value) throws ADTException {
        if (!isDefined(key)) throw new ADTException("Key " + key + " is not defined.");
        map.put(key, value);
    }

    @Override public synchronized Map<K, V> getContent() { return map; }

    @Override public synchronized IDictionary<K, V> copy() {
        MyDictionary<K, V> copy = new MyDictionary<>();
        copy.map.putAll(map);
        return copy;
    }

    @Override public synchronized String toString() { return map.toString(); }

    @Override
    public synchronized void remove(K key) throws interpreter.exceptions.ADTException {
        if (!map.containsKey(key)) {
            throw new interpreter.exceptions.ADTException("Key not found");
        }
        map.remove(key);
    }
}