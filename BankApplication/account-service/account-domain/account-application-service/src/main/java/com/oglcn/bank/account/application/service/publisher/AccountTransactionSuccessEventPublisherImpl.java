package com.oglcn.bank.account.application.service.publisher;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.account.AccountTransactionSuccessEvent;
import com.oglcn.bank.publisher.event.account.AccountTransactionSuccessEventPublisher;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionSuccessEventPublisherImpl implements AccountTransactionSuccessEventPublisher {
    private final KafkaTemplate<String,Object> kafkaTemplate;
    private static final String TOPIC = KafkaTopics.ACCOUNT_TRANSACTION_SUCCESS_EVENT;

    public AccountTransactionSuccessEventPublisherImpl(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(AccountTransactionSuccessEvent event) {
        kafkaTemplate.send(TOPIC,event);
    }

    @Override
    public void publish(AccountTransactionSuccessEvent event, String key) {
        kafkaTemplate.send(TOPIC,key,event);
    }
}
