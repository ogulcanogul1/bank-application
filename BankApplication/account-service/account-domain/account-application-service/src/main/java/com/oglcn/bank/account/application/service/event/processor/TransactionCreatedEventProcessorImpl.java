package com.oglcn.bank.account.application.service.event.processor;

import com.oglcn.bank.account.application.service.exception.AccountOperationException;
import com.oglcn.bank.account.application.service.handler.event.TransactionCreatedEventHandler;
import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;
import com.oglcn.bank.processor.event.TransactionCreatedEventProcessor;
import org.springframework.stereotype.Component;

@Component
public class TransactionCreatedEventProcessorImpl implements TransactionCreatedEventProcessor {

    private final TransactionCreatedEventHandler transactionCreatedEventHandler;

    public TransactionCreatedEventProcessorImpl(TransactionCreatedEventHandler transactionCreatedEventHandler){
        this.transactionCreatedEventHandler = transactionCreatedEventHandler;
    }
    @Override
    public void process(TransactionCreatedEvent event) {
        try{
            transactionCreatedEventHandler.handle(event);
        }
        catch (Exception e){
            throw new AccountOperationException(
                    event.correlationId(),
                    e.getMessage(),
                    event.transactionId(),
                    event.senderAccountId(),
                    event.receiverAccountId()
                    );
        }

    }
}
