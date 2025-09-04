package com.oglcn.bank.account.application.service.event.processor;

import com.oglcn.bank.account.application.service.exception.AccountOperationException;
import com.oglcn.bank.account.application.service.handler.event.TransactionReversedEventHandler;
import com.oglcn.bank.payload.transaction.event.TransactionReversedEvent;
import com.oglcn.bank.processor.event.TransactionReversedEventProcessor;
import org.springframework.stereotype.Component;

@Component
public class TransactionReversedEventProcessorImpl implements TransactionReversedEventProcessor {

    private final TransactionReversedEventHandler transactionReversedEventHandler;

    public TransactionReversedEventProcessorImpl(TransactionReversedEventHandler transactionReversedEventHandler) {
        this.transactionReversedEventHandler = transactionReversedEventHandler;
    }

    @Override
    public void process(TransactionReversedEvent event) {
        try {
            transactionReversedEventHandler.handle(event);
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
