package com.oglcn.bank.transaction.application.service.port.processor;

import com.oglcn.bank.payload.account.AccountTransactionReversedSuccessEvent;
import com.oglcn.bank.processor.event.AccountTransactionReversedSuccessEventProcessor;
import com.oglcn.bank.transaction.application.service.port.handler.event.AccountTransactionReversedSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionReversedSuccessEventProcessorImpl implements AccountTransactionReversedSuccessEventProcessor {


    private final AccountTransactionReversedSuccessHandler accountTransactionReversedSuccessHandler;

    public AccountTransactionReversedSuccessEventProcessorImpl(AccountTransactionReversedSuccessHandler accountTransactionReversedSuccessHandler) {
        this.accountTransactionReversedSuccessHandler = accountTransactionReversedSuccessHandler;
    }

    @Override
    public void process(AccountTransactionReversedSuccessEvent event) {
        accountTransactionReversedSuccessHandler.handle(event);
    }
}
