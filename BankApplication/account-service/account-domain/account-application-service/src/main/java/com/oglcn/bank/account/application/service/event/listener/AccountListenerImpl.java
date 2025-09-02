package com.oglcn.bank.account.application.service.event.listener;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;
import com.oglcn.bank.payload.transaction.event.TransactionReversedEvent;
import com.oglcn.bank.processor.event.TransactionCreatedEventProcessor;
import com.oglcn.bank.processor.event.TransactionReversedEventProcessor;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@KafkaListener(topics = {KafkaTopics.TRANSACTION_CREATED_EVENT, KafkaTopics.TRANSACTION_REVERSED_EVENT})
public class AccountListenerImpl {

    private final TransactionCreatedEventProcessor transactionCreatedEventProcessor;
    private final TransactionReversedEventProcessor transactionReversedEventProcessor;

    public AccountListenerImpl(TransactionCreatedEventProcessor transactionCreatedEventProcessor, TransactionReversedEventProcessor transactionReversedEventProcessor) {
        this.transactionCreatedEventProcessor = transactionCreatedEventProcessor;
        this.transactionReversedEventProcessor = transactionReversedEventProcessor;
    }

    @KafkaHandler
    public void listen(TransactionCreatedEvent transactionCreatedEvent){

        transactionCreatedEventProcessor.process(transactionCreatedEvent);
    }

    @KafkaHandler
    public void listen(TransactionReversedEvent transactionReversedEvent){
        transactionReversedEventProcessor.process(transactionReversedEvent);
    }
}
