package com.oglcn.bank.publisher.event;

import com.oglcn.bank.payload.Event;

public interface EventPublisher<T extends Event> {
    void publish(T event);
    void publish(T event,String key);
}
