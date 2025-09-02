package com.oglcn.bank.processor.event;

import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;

public interface AccountTransactionFailedEventProcessor
        extends EventProcessor<AccountTransactionFailedEvent> {
}
