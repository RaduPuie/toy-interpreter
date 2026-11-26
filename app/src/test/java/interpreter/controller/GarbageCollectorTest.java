package interpreter.controller;

import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GarbageCollectorTest {

    private static final Map<Integer, IValue> EX9_HEAP = Map.of(
            1, new IntValue(20),
            2, new RefValue(1, new IntType()),
            3, new IntValue(30));
    private static final List<IValue> EX9_SYMTABLE = List.of(
            new RefValue(3, new IntType()),
            new RefValue(2, new RefType(new IntType())));

    @Test
    void rootsAreTheAddressesInTheSymTable() {
        Set<Integer> roots = GarbageCollector.getAddrFromSymTable(
                List.of(new RefValue(3, new IntType()), new IntValue(3), new RefValue(2, new IntType())));
        assertEquals(Set.of(2, 3), roots);
    }

    @Test
    void unsafeCollectorRemovesALocationReachableThroughTheHeap() {
        Set<Integer> roots = GarbageCollector.getAddrFromSymTable(EX9_SYMTABLE);
        Map<Integer, IValue> heap = GarbageCollector.unsafeGarbageCollector(roots, EX9_HEAP);
        assertEquals(Set.of(2, 3), heap.keySet());
    }

    @Test
    void safeCollectorKeepsEx9Intact() {
        Set<Integer> roots = GarbageCollector.getAddrFromSymTable(EX9_SYMTABLE);
        Map<Integer, IValue> heap = GarbageCollector.safeGarbageCollector(roots, EX9_HEAP);
        assertEquals(EX9_HEAP, heap);
    }

    @Test
    void exercise2KeepsOnlyReachableLocations() {
        Map<Integer, IValue> heap = Map.of(
                1, new IntValue(7),
                2, new IntValue(8),
                3, new RefValue(2, new IntType()),
                4, new RefValue(1, new IntType()),
                5, new RefValue(4, new RefType(new IntType())));
        List<IValue> symTable = List.of(
                new RefValue(3, new RefType(new IntType())),
                new IntValue(0));

        Set<Integer> roots = GarbageCollector.getAddrFromSymTable(symTable);
        assertEquals(Set.of(3), roots);
        assertEquals(Set.of(2, 3), GarbageCollector.reachableAddresses(roots, heap));

        assertEquals(Map.of(3, new RefValue(2, new IntType())),
                GarbageCollector.unsafeGarbageCollector(roots, heap));
        assertEquals(Map.of(2, new IntValue(8), 3, new RefValue(2, new IntType())),
                GarbageCollector.safeGarbageCollector(roots, heap));
    }

    @Test
    void nullReferenceKeepsNothing() {
        Map<Integer, IValue> heap = Map.of(1, new IntValue(5));
        Set<Integer> roots = GarbageCollector.getAddrFromSymTable(List.of(new RefValue(0, new IntType())));
        assertTrue(GarbageCollector.safeGarbageCollector(roots, heap).isEmpty());
    }

    @Test
    void reachabilityTerminatesEvenOnACycle() {
        Map<Integer, IValue> heap = Map.of(
                1, new RefValue(2, new IntType()),
                2, new RefValue(1, new IntType()),
                3, new IntValue(9));
        assertEquals(Set.of(1, 2), GarbageCollector.reachableAddresses(Set.of(1), heap));
    }

    @Test
    void keepsTheLocationsReachableThroughTheHeap() {
        Map<Integer, IValue> heap = Map.of(
                1, new IntValue(20), 2, new RefValue(1, new IntType()),
                3, new IntValue(30), 4, new IntValue(7));
        Set<Integer> roots = GarbageCollector.getAddrFromSymTable(EX9_SYMTABLE);
        Map<Integer, IValue> kept = GarbageCollector.safeGarbageCollector(roots, heap);
        assertEquals(Set.of(1, 2, 3), kept.keySet());
    }
}
