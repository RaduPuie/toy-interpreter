package interpreter.model.exp;
import interpreter.model.adt.IDictionary;
import interpreter.model.adt.IHeap;
import interpreter.model.value.IValue;
import interpreter.model.value.RefValue;
import interpreter.exceptions.MyException;
import interpreter.exceptions.ExpressionException;

public record ReadHeapExp(IExp exp) implements IExp {
    @Override
    public IValue eval(IDictionary<String, IValue> symTable, IHeap heap) throws MyException {
        if (!(exp.eval(symTable, heap) instanceof RefValue(int address, var locationType)))
            throw new ExpressionException("rH: the expression " + exp + " is not a reference");
        if (!heap.isDefined(address))
            throw new ExpressionException("rH: address " + address + " is not in the heap");
        return heap.get(address);
    }
    @Override public String toString() { return "rH(" + exp + ")"; }
}
