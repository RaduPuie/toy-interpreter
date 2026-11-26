package interpreter.model.exp;
import interpreter.model.adt.IHeap;
import interpreter.exceptions.ExpressionException;
import interpreter.exceptions.MyException;
import interpreter.model.adt.IDictionary;
import interpreter.model.value.*;

public record RelationalExp(Relop op, IExp left, IExp right) implements IExp {
    @Override
    public IValue eval(IDictionary<String, IValue> symTable, IHeap heap) throws MyException {
        if (!(left.eval(symTable, heap) instanceof IntValue(int n1)))
            throw new ExpressionException("First operand is not an integer");
        if (!(right.eval(symTable, heap) instanceof IntValue(int n2)))
            throw new ExpressionException("Second operand is not an integer");

        return switch (op) {
            case LESS -> new BoolValue(n1 < n2);
            case LESS_OR_EQUAL -> new BoolValue(n1 <= n2);
            case EQUAL -> new BoolValue(n1 == n2);
            case NOT_EQUAL -> new BoolValue(n1 != n2);
            case GREATER -> new BoolValue(n1 > n2);
            case GREATER_OR_EQUAL -> new BoolValue(n1 >= n2);
        };
    }

    @Override
    public String toString() {
        String symbol = switch (op) {
            case LESS -> "<";
            case LESS_OR_EQUAL -> "<=";
            case EQUAL -> "==";
            case NOT_EQUAL -> "!=";
            case GREATER -> ">";
            case GREATER_OR_EQUAL -> ">=";
        };
        return left + " " + symbol + " " + right;
    }
}
