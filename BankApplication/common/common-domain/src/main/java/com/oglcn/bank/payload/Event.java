package com.oglcn.bank.payload;

public interface Event {
    String getCorrelationId();
    void setCorrelationId(String correlationId);
}
