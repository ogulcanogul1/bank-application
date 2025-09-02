package com.oglcn.bank.transaction.application.service.port.publisher;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.transaction.event.TransactionReversedEvent;
import com.oglcn.bank.publisher.event.transaction.TransactionReversedEventPublisher;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class TransactionReversedEventPublisherImpl implements TransactionReversedEventPublisher {

    private final KafkaTemplate<String,Object> kafkaTemplate;
    private final static String TOPIC = KafkaTopics.TRANSACTION_REVERSED_EVENT;

    public TransactionReversedEventPublisherImpl(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(TransactionReversedEvent event) {
        kafkaTemplate.send(TOPIC,event);
    }

    @Override
    public void publish(TransactionReversedEvent event, String key) {
        kafkaTemplate.send(TOPIC,key,event);
    }
}
