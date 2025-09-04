package com.oglcn.bank.transaction.application.service.port.listener;

import com.oglcn.bank.kafka.KafkaTopics;
import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;
import com.oglcn.bank.payload.account.AccountTransactionReversedSuccessEvent;
import com.oglcn.bank.payload.account.AccountTransactionSuccessEvent;
import com.oglcn.bank.processor.event.AccountTransactionFailedEventProcessor;
import com.oglcn.bank.processor.event.AccountTransactionReversedSuccessEventProcessor;
import com.oglcn.bank.processor.event.AccountTransactionSuccessEventProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@KafkaListener(topics = {
        KafkaTopics.ACCOUNT_TRANSACTION_SUCCESS_EVENT ,
        KafkaTopics.ACCOUNT_TRANSACTION_FAILED_EVENT,
        KafkaTopics.ACCOUNT_TRANSACTION_REVERSED_SUCCESS_EVENT})
@Component
@RequiredArgsConstructor
@Slf4j
public class TransactionListenerImpl {

    private final AccountTransactionSuccessEventProcessor accountTransactionSuccessEventProcessor;
    private final AccountTransactionFailedEventProcessor accountTransactionFailedEventProcessor;
    private final AccountTransactionReversedSuccessEventProcessor accountTransactionReversedSuccessEventProcessor;

    private static final String KEY_CORRELATION_ID = "correlationId";


    @KafkaHandler
    public void handleTransaction(AccountTransactionSuccessEvent accountTransactionSuccessEvent){
        MDC.put(KEY_CORRELATION_ID,accountTransactionSuccessEvent.correlationId());
        accountTransactionSuccessEventProcessor.process(accountTransactionSuccessEvent);
        log.info("AccountTransactionSuccessEvent sended transactionId:" + accountTransactionSuccessEvent.transactionId());
        MDC.remove(KEY_CORRELATION_ID);
    }

    @KafkaHandler
    public void handleTransaction(AccountTransactionFailedEvent accountTransactionFailedEvent){
        MDC.put(KEY_CORRELATION_ID,accountTransactionFailedEvent.correlationId());
        accountTransactionFailedEventProcessor.process(accountTransactionFailedEvent);
        log.info("AccountTransactionFailedEvent sended transactionId:" + accountTransactionFailedEvent.transactionId());
        MDC.remove(KEY_CORRELATION_ID);
    }

    @KafkaHandler
    public void handleTransaction(AccountTransactionReversedSuccessEvent accountTransactionReversedSuccessEvent){
        MDC.put(KEY_CORRELATION_ID,accountTransactionReversedSuccessEvent.correlationId());
        accountTransactionReversedSuccessEventProcessor.process(accountTransactionReversedSuccessEvent);
        log.info("AccountTransactionReversedSuccessEvent sended transactionId:" + accountTransactionReversedSuccessEvent.transactionId());
        MDC.remove(KEY_CORRELATION_ID);
    }
}
