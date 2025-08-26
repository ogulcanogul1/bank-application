package com.oglcn.bank.valueobject;

import java.util.Objects;

public abstract class BaseId<T> {
    private T value;

    protected BaseId(T value) {
        this.value = value;
    }

    protected T getId() {
        return value;
    }

    protected void setId(T value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BaseId<?> baseId = (BaseId<?>) o;
        return Objects.equals(value, baseId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
