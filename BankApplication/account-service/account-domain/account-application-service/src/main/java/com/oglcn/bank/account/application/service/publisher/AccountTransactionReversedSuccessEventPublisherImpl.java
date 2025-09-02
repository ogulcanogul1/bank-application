package com.oglcn.bank.account.application.service.publisher;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.account.AccountTransactionReversedSuccessEvent;
import com.oglcn.bank.publisher.event.account.AccountTransactionReversedSuccessEventPublisher;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class AccountTransactionReversedSuccessEventPublisherImpl
        implements AccountTransactionReversedSuccessEventPublisher {


    private final KafkaTemplate<String,Object> kafkaTemplate;
    private final static String TOPIC = KafkaTopics.ACCOUNT_TRANSACTION_REVERSED_SUCCESS_EVENT;

    public AccountTransactionReversedSuccessEventPublisherImpl(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(AccountTransactionReversedSuccessEvent event) {
        kafkaTemplate.send(TOPIC , event);
    }

    @Override
    public void publish(AccountTransactionReversedSuccessEvent event, String key) {
        kafkaTemplate.send(TOPIC , key ,event);
    }
}
