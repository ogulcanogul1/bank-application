package com.oglcn.bank.transaction.application.service.port.processor;

import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;
import com.oglcn.bank.processor.event.AccountTransactionFailedEventProcessor;
import com.oglcn.bank.transaction.application.service.port.handler.event.AccountTransactionFailedHandler;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionFailedProcessorImpl implements AccountTransactionFailedEventProcessor {

    private final AccountTransactionFailedHandler accountTransactionFailedHandler;

    public AccountTransactionFailedProcessorImpl(AccountTransactionFailedHandler accountTransactionFailedHandler) {
        this.accountTransactionFailedHandler = accountTransactionFailedHandler;
    }

    @Override
    public void process(AccountTransactionFailedEvent event) {
        accountTransactionFailedHandler.handle(event);
    }
}
