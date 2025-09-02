package com.oglcn.bank.publisher.event.transaction;

import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;
import com.oglcn.bank.publisher.event.EventPublisher;

public interface TransactionCreatedEventPublisher extends EventPublisher<TransactionCreatedEvent> {
}
