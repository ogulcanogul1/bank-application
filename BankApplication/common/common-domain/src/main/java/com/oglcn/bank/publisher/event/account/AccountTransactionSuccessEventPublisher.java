package com.oglcn.bank.publisher.event.account;

import com.oglcn.bank.payload.account.AccountTransactionSuccessEvent;
import com.oglcn.bank.publisher.event.EventPublisher;

public interface AccountTransactionSuccessEventPublisher extends EventPublisher<AccountTransactionSuccessEvent> {
}
