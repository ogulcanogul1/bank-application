package com.oglcn.bank.processor.event;

import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;

public interface TransactionCreatedEventProcessor extends EventProcessor<TransactionCreatedEvent> {
}
