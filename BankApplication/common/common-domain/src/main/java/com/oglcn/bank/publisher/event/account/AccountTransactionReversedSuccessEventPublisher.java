package com.oglcn.bank.publisher.event.account;

import com.oglcn.bank.payload.account.AccountTransactionReversedSuccessEvent;
import com.oglcn.bank.publisher.event.EventPublisher;

public interface AccountTransactionReversedSuccessEventPublisher
        extends EventPublisher<AccountTransactionReversedSuccessEvent> {
}
