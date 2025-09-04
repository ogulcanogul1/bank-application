package com.oglcn.bank.account.application.service.event.listener;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;
import com.oglcn.bank.payload.transaction.event.TransactionReversedEvent;
import com.oglcn.bank.processor.event.TransactionCreatedEventProcessor;
import com.oglcn.bank.processor.event.TransactionReversedEventProcessor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@KafkaListener(topics = {KafkaTopics.TRANSACTION_CREATED_EVENT, KafkaTopics.TRANSACTION_REVERSED_EVENT})
public class AccountListenerImpl {

    private final TransactionCreatedEventProcessor transactionCreatedEventProcessor;
    private final TransactionReversedEventProcessor transactionReversedEventProcessor;

    private static final String KEY_CORRELATION_ID = "correlationId";

    public AccountListenerImpl(TransactionCreatedEventProcessor transactionCreatedEventProcessor, TransactionReversedEventProcessor transactionReversedEventProcessor) {
        this.transactionCreatedEventProcessor = transactionCreatedEventProcessor;
        this.transactionReversedEventProcessor = transactionReversedEventProcessor;
    }

    @KafkaHandler
    public void listen(TransactionCreatedEvent transactionCreatedEvent){

        MDC.put(KEY_CORRELATION_ID,transactionCreatedEvent.correlationId());
        transactionCreatedEventProcessor.process(transactionCreatedEvent);
        log.info("Processing OrderCreatedEvent for orderId={}", transactionCreatedEvent.transactionId());
        MDC.remove(KEY_CORRELATION_ID);
    }

    @KafkaHandler
    public void listen(TransactionReversedEvent transactionReversedEvent){
        MDC.put(KEY_CORRELATION_ID,transactionReversedEvent.correlationId());
        transactionReversedEventProcessor.process(transactionReversedEvent);
        log.info("Processing OrderCreatedEvent for orderId={}", transactionReversedEvent.transactionId());
        MDC.remove(KEY_CORRELATION_ID);
    }
}
