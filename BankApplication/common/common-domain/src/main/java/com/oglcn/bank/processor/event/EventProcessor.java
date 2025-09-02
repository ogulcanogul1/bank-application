package com.oglcn.bank.processor.event;

import com.oglcn.bank.payload.Event;

public interface EventProcessor<T extends Event> {

    void process(T event);
}
