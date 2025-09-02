package com.oglcn.bank.publisher.event.account;

import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;
import com.oglcn.bank.publisher.event.EventPublisher;

public interface AccountTransactionFailedEventPublisher extends EventPublisher<AccountTransactionFailedEvent> {
}
