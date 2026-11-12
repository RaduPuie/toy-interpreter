package interpreter.model.value;

import interpreter.model.type.IType;
import interpreter.model.type.StringType;

import java.util.Objects;

public class StringValue implements IValue {
    private String val;

    public StringValue(String val) {
        this.val = val;
    }

    public String getVal() {
        return val;
    }

    @Override
    public IType getType() {
        return new StringType();
    }

    @Override
    public boolean equals(Object another) {
        if (this == another) return true;
        if (!(another instanceof StringValue)) return false;
        StringValue that = (StringValue) another;
        return Objects.equals(this.val, that.val);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.val);
    }

    @Override
    public String toString() {
        return val;
    }
}