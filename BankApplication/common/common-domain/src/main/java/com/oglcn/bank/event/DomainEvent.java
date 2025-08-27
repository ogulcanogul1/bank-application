package com.oglcn.bank.event;

public interface DomainEvent<T> {
    void publish(T event);
}
