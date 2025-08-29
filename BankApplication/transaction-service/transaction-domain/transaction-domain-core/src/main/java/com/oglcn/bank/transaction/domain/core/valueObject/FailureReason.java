package com.oglcn.bank.transaction.domain.core.valueObject;

import java.util.Objects;

public class FailureReason {

    private final String reason;

    public String getReason() {
        return reason;
    }

    public FailureReason(String reason) {
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Failure reason cannot be blank");
        }
        this.reason = reason;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FailureReason)) return false;
        FailureReason that = (FailureReason) o;
        return Objects.equals(reason, that.reason);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reason);
    }

    @Override
    public String toString() {
        return reason;
    }
}
