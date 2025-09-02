package com.oglcn.bank.publisher.event.transaction;

import com.oglcn.bank.payload.transaction.event.TransactionReversedEvent;
import com.oglcn.bank.publisher.event.EventPublisher;

public interface TransactionReversedEventPublisher extends EventPublisher<TransactionReversedEvent> {
}
