package com.oglcn.bank.transaction.application.service.port.publisher;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.transaction.event.TransactionCreatedEvent;
import com.oglcn.bank.publisher.event.transaction.TransactionCreatedEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransactionCreatedEventPublisherImpl implements TransactionCreatedEventPublisher {

    private final KafkaTemplate<String, Object> transactionCreatedEventKafkaTemplate;

    private final static String TOPIC = KafkaTopics.TRANSACTION_CREATED_EVENT;
    @Override
    public void publish(TransactionCreatedEvent event) {
        transactionCreatedEventKafkaTemplate.send(TOPIC,event);
    }

    @Override
    public void publish(TransactionCreatedEvent event, String key) {
        transactionCreatedEventKafkaTemplate.send(TOPIC,key,event);
    }
}
