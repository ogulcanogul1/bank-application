package com.oglcn.bank.transaction.application.service.port.listener;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;
import com.oglcn.bank.payload.account.AccountTransactionReversedSuccessEvent;
import com.oglcn.bank.payload.account.AccountTransactionSuccessEvent;
import com.oglcn.bank.processor.event.AccountTransactionFailedEventProcessor;
import com.oglcn.bank.processor.event.AccountTransactionReversedSuccessEventProcessor;
import com.oglcn.bank.processor.event.AccountTransactionSuccessEventProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@KafkaListener(topics = {
        KafkaTopics.ACCOUNT_TRANSACTION_SUCCESS_EVENT ,
        KafkaTopics.ACCOUNT_TRANSACTION_FAILED_EVENT,
        KafkaTopics.ACCOUNT_TRANSACTION_REVERSED_SUCCESS_EVENT})
@Component
@RequiredArgsConstructor
public class TransactionListenerImpl {

    private final AccountTransactionSuccessEventProcessor accountTransactionSuccessEventProcessor;
    private final AccountTransactionFailedEventProcessor accountTransactionFailedEventProcessor;
    private final AccountTransactionReversedSuccessEventProcessor accountTransactionReversedSuccessEventProcessor;



    @KafkaHandler
    public void handleTransaction(AccountTransactionSuccessEvent accountTransactionSuccessEvent){
        accountTransactionSuccessEventProcessor.process(accountTransactionSuccessEvent);
    }

    @KafkaHandler
    public void handleTransaction(AccountTransactionFailedEvent accountTransactionFailedEvent){
        accountTransactionFailedEventProcessor.process(accountTransactionFailedEvent);
    }

    @KafkaHandler
    public void handleTransaction(AccountTransactionReversedSuccessEvent accountTransactionReversedSuccessEvent){
        accountTransactionReversedSuccessEventProcessor.process(accountTransactionReversedSuccessEvent);
    }
}
