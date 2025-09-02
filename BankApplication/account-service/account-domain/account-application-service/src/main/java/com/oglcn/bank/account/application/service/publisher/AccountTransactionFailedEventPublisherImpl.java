package com.oglcn.bank.account.application.service.publisher;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;
import com.oglcn.bank.publisher.event.account.AccountTransactionFailedEventPublisher;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionFailedEventPublisherImpl implements AccountTransactionFailedEventPublisher {

    private final KafkaTemplate<String,Object> kafkaTemplate;
    private final static String TOPIC = KafkaTopics.ACCOUNT_TRANSACTION_FAILED_EVENT;

    public AccountTransactionFailedEventPublisherImpl(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(AccountTransactionFailedEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }

    @Override
    public void publish(AccountTransactionFailedEvent event, String key) {
        kafkaTemplate.send(TOPIC, key,event);
    }
}
