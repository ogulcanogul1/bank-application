package com.oglcn.bank.account.application.exception;

import com.oglcn.bank.account.application.service.exception.AccountOperationException;
import com.oglcn.bank.payload.account.AccountTransactionFailedEvent;
import com.oglcn.bank.publisher.event.account.AccountTransactionFailedEventPublisher;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    private final AccountTransactionFailedEventPublisher accountTransactionFailedEventPublisher;

    public GlobalExceptionHandler(AccountTransactionFailedEventPublisher accountTransactionFailedEventPublisher) {
        this.accountTransactionFailedEventPublisher = accountTransactionFailedEventPublisher;
    }

    @ExceptionHandler(AccountOperationException.class)
    public void handleException(AccountOperationException ex) {
        log.error("Error occurred: ", ex);

        AccountTransactionFailedEvent failedEvent = new AccountTransactionFailedEvent(
                ex.getCorrelationId(),
                ex.getTransactionId(),
                ex.getReceiverAccount(),
                ex.getSenderAccount(),
                ex.getMessage()
        );
        accountTransactionFailedEventPublisher.publish(
                failedEvent,
                ex.getTransactionId().toString()
                );
    }
}
