package com.oglcn.bank.transaction.application.service.port.processor;

import com.oglcn.bank.payload.account.AccountTransactionSuccessEvent;
import com.oglcn.bank.processor.event.AccountTransactionSuccessEventProcessor;
import com.oglcn.bank.transaction.application.service.port.handler.event.AccountTransactionSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionSuccessProcessorImpl implements AccountTransactionSuccessEventProcessor {

    private final AccountTransactionSuccessHandler accountTransactionSuccessHandler;

    public AccountTransactionSuccessProcessorImpl(AccountTransactionSuccessHandler accountTransactionSuccessHandler) {
        this.accountTransactionSuccessHandler = accountTransactionSuccessHandler;
    }

    @Override
    public void process(AccountTransactionSuccessEvent event) {
        accountTransactionSuccessHandler.handle(event);
    }
}
